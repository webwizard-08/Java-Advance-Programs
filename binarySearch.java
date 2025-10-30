public class BinarySearch {
public static int binarySearch(int[] arr, int target) {
int start = 0, end = arr.length - 1;

while (start <= end) {
int mid = start + (end - start) / 2; // Prevents overflow
if (arr[mid] == target) {
return mid; // Target found
} else if (arr[mid] < target) {
start = mid + 1; // Search right half
} else {
end = mid - 1; // Search left half
}
}
return -1; // Target not found
}

public static void main(String[] args) {
int[] arr = {2, 4, 6, 8, 10};
int target = 6;
int result = binarySearch(arr, target);
System.out.println(result != -1 ? "Found at index: " + result : "Not found");
}
}
