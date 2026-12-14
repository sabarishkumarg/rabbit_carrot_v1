
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] a = new char[n][m];

        for (int i = 0; i < n; i++) {
            a[i] = sc.next().toCharArray();
        }

        int sr = sc.nextInt();
        int scol = sc.nextInt();
        int er = sc.nextInt();
        int ecol = sc.nextInt();

        int[][] dist = new int[n][m];

        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, scol});
        dist[sr][scol] = 0;

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            if (r == er && c == ecol) {
                System.out.println(dist[r][c]);
                return;
            }

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < m &&
                    a[nr][nc] == '0' &&
                    dist[nr][nc] == -1) {

                    dist[nr][nc] = dist[r][c] + 1;
                    q.add(new int[]{nr, nc});
                }
            }
        }

        System.out.println(-1);
    }
}
