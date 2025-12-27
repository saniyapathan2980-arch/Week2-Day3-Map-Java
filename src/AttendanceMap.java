import java.util.LinkedHashMap;
import java.util.Scanner;

public class AttendanceMap {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> attendance = new LinkedHashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter roll number:");
            int roll = sc.nextInt();

            System.out.println("Enter attendance (Present/Absent):");
            String status = sc.next();

            attendance.put(roll, status);
        }

        System.out.println("Attendance List:");
        for (Integer key : attendance.keySet()) {
            System.out.println(key + " -> " + attendance.get(key));
        }
    }
}

// week 2 day 3 completed