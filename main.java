import java.io.*;
import java.util.*;

public class Main {

    static class Student {
        double studyHours;
        double attendance;
        double previousMarks;
        double assignmentScore;
        double finalMarks;

        Student(double sh, double att, double pm, double as, double fm) {
            studyHours = sh;
            attendance = att;
            previousMarks = pm;
            assignmentScore = as;
            finalMarks = fm;
        }
    }

    public static void main(String[] args) {

        String filePath = "students.csv";

        List<Student> students = loadData(filePath);

        if (students.isEmpty()) {
            System.out.println("Data load nahi hua.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT PERFORMANCE PREDICTION =====");

        System.out.print("Study Hours: ");
        double sh = sc.nextDouble();

        System.out.print("Attendance: ");
        double att = sc.nextDouble();

        System.out.print("Previous Marks: ");
        double pm = sc.nextDouble();

        System.out.print("Assignment Score: ");
        double as = sc.nextDouble();

        double result = predict(students, sh, att, pm, as);

        System.out.println("\nPredicted Final Marks: " + result);

        if (result >= 75)
            System.out.println("Performance: Excellent");
        else if (result >= 60)
            System.out.println("Performance: Good");
        else if (result >= 40)
            System.out.println("Performance: Average");
        else
            System.out.println("Performance: Poor");

        sc.close();
    }

    static List<Student> loadData(String filePath) {

        List<Student> list = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(filePath));

            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                String[] v = line.split(",");

                list.add(
                        new Student(
                                Double.parseDouble(v[0]),
                                Double.parseDouble(v[1]),
                                Double.parseDouble(v[2]),
                                Double.parseDouble(v[3]),
                                Double.parseDouble(v[4])
                        )
                );
            }

            br.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    static double predict(
            List<Student> students,
            double sh,
            double att,
            double pm,
            double as) {

        double weighted = 0;
        double totalWeight = 0;

        for (Student s : students) {

            double distance =
                    Math.abs(s.studyHours - sh)
                            +
                            Math.abs(s.attendance - att) / 10
                            +
                            Math.abs(s.previousMarks - pm) / 10
                            +
                            Math.abs(s.assignmentScore - as) / 10;

            double weight = 1.0 / (distance + 1);

            weighted += weight * s.finalMarks;
            totalWeight += weight;
        }

        return weighted / totalWeight;
    }
}
