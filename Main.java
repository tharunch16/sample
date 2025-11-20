
import java.util.*;
public class Main
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        int result = 0;
        for (int i = 1 ; i <=input ; i++){
            int n = sc.nextInt();
            result += n;

        }
        System.out.println("result ="+result);
    }
}