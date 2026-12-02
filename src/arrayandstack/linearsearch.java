package arrayandstack;
import java.util.Scanner;
public class linearsearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student ID: ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Registered Student IDs:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        System.out.print("Enter ID to search: ");
        int key = sc.nextInt();

        int found = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                found = i;
                break;
            }
        }

        if (found != -1) {
            System.out.println("Student found at position " + (found + 1));
        } else {
            System.out.println("Student ID not found");
        }
    }
}


