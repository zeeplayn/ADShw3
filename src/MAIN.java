import java.util.Arrays;

public class MAIN {

    // task 1 Anagram Sort Checker
    public static String checkAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) return "NO";
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        return Arrays.equals(c1, c2) ? "YES" : "NO";
    }

    // task 2 K-th Smallest Element
    public static int kthSmallest(int[] arr, int k) {
        Arrays.sort(arr);
        return arr[k - 1]; // k-й по счёту элемент имеет индекс k-1
    }

    // task 3 Median Element
    public static int findMedian(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        if (n % 2 == 1) {
            return arr[n / 2];
        } else {
            return (arr[n / 2 - 1] + arr[n / 2]) / 2;
        }
    }

    // task 4 Optimal Shipping Capacity
    public static int minShippingCapacity(int[] weights, int days) {
        int left = 0, right = 0;
        for (int w : weights) {
            left = Math.max(left, w);   // вместимость не может быть меньше самого тяжёлого пакета
            right += w;                 // максимум: всё за 1 день
        }

        // Бинарный поиск по ответу
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canShip(weights, days, mid)) {
                right = mid;      // mid подходит, пробуем уменьшить
            } else {
                left = mid + 1;   // mid не хватает, увеличиваем
            }
        }
        return left;
    }

    // Вспомогательная функция: можно ли отправить все грузы за days дней с грузоподъёмностью capacity
    private static boolean canShip(int[] weights, int days, int capacity) {
        int currentLoad = 0;
        int daysNeeded = 1;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                daysNeeded++;
                currentLoad = w;
            } else {
                currentLoad += w;
            }
        }
        return daysNeeded <= days;
    }

    // checker
    public static void main(String[] args) {
        System.out.println("task 1");
        System.out.println(checkAnagram("listen", "silent")); // Output: YES

        System.out.println("\ntask 2");
        int[] arr2 = {7, 2, 9, 4, 1, 5};
        System.out.println(kthSmallest(arr2, 3)); // Output: 4

        System.out.println("\ntask 3");
        int[] arr3 = {2, 2, 1, 2, 3, 2, 2};
        System.out.println(findMedian(arr3)); // Output: 2

        System.out.println("\ntask 4");
        int[] weights4 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(minShippingCapacity(weights4, 5)); // Output: 15
    }
}