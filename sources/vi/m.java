package vi;

import android.app.Application;
import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes11.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static String f381933a;

    /* renamed from: b, reason: collision with root package name */
    public static String f381934b;

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f381935c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f381936d = new k();

    static {
        new l();
    }

    public static Context a() {
        Application applicationA;
        if (pg.d.c()) {
            return pg.d.d().f326958b;
        }
        synchronized (a.class) {
            applicationA = a.f381890a;
            if (applicationA == null) {
                applicationA = a.a();
                a.f381890a = applicationA;
                if (applicationA == null) {
                    throw new IllegalStateException("Please make sure you do not call Applications#context() before or inside Application#attachBaseContext(Context). If you have to, please call Applications#attach(Application) first.");
                }
            }
        }
        return applicationA;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00a3 -> B:69:0x00a6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r6) {
        /*
            java.lang.String r0 = vi.m.f381933a
            if (r0 == 0) goto L5
            return r0
        L5:
            int r0 = android.os.Process.myPid()
            java.lang.String r1 = ""
            if (r0 > 0) goto Lf
            goto La6
        Lf:
            if (r6 != 0) goto L15
            android.content.Context r6 = a()
        L15:
            java.lang.String r2 = "activity"
            java.lang.Object r6 = r6.getSystemService(r2)
            android.app.ActivityManager r6 = (android.app.ActivityManager) r6
            r2 = 0
            if (r6 == 0) goto L46
            java.util.List r6 = r6.getRunningAppProcesses()
            if (r6 == 0) goto L46
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Exception -> L3b
        L2a:
            boolean r3 = r6.hasNext()     // Catch: java.lang.Exception -> L3b
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r6.next()     // Catch: java.lang.Exception -> L3b
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3     // Catch: java.lang.Exception -> L3b
            int r4 = r3.pid     // Catch: java.lang.Exception -> L3b
            if (r4 != r0) goto L2a
            goto L40
        L3b:
            r6 = move-exception
            r6.getMessage()
        L3f:
            r3 = r2
        L40:
            if (r3 == 0) goto L46
            java.lang.String r1 = r3.processName
            goto La6
        L46:
            r6 = 128(0x80, float:1.8E-43)
            byte[] r6 = new byte[r6]
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r4.<init>()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.String r5 = "/proc/"
            r4.append(r5)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r4.append(r0)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.String r0 = "/cmdline"
            r4.append(r0)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            int r0 = r3.read(r6)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L93
            if (r0 <= 0) goto L8d
            r2 = 0
            r4 = r2
        L6d:
            if (r4 >= r0) goto L78
            r5 = r6[r4]     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L93
            if (r5 > 0) goto L75
            r0 = r4
            goto L78
        L75:
            int r4 = r4 + 1
            goto L6d
        L78:
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L93
            java.lang.String r5 = "UTF-8"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r5)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L93
            r4.<init>(r6, r2, r0, r5)     // Catch: java.lang.Throwable -> L91 java.lang.Exception -> L93
            r3.close()     // Catch: java.lang.Exception -> L87
            goto L8b
        L87:
            r6 = move-exception
            r6.getMessage()
        L8b:
            r1 = r4
            goto La6
        L8d:
            r3.close()     // Catch: java.lang.Exception -> La2
            goto La6
        L91:
            r6 = move-exception
            goto Laa
        L93:
            r6 = move-exception
            r2 = r3
            goto L99
        L96:
            r6 = move-exception
            goto La9
        L98:
            r6 = move-exception
        L99:
            r6.getMessage()     // Catch: java.lang.Throwable -> L96
            if (r2 == 0) goto La6
            r2.close()     // Catch: java.lang.Exception -> La2
            goto La6
        La2:
            r6 = move-exception
            r6.getMessage()
        La6:
            vi.m.f381933a = r1
            return r1
        La9:
            r3 = r2
        Laa:
            if (r3 == 0) goto Lb4
            r3.close()     // Catch: java.lang.Exception -> Lb0
            goto Lb4
        Lb0:
            r0 = move-exception
            r0.getMessage()
        Lb4:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vi.m.b(android.content.Context):java.lang.String");
    }

    public static boolean c(Context context) {
        String packageName = context.getPackageName();
        String strB = b(context);
        if (strB == null || strB.length() == 0) {
            strB = "";
        }
        return packageName.equals(strB);
    }

    public static long d(String str, long j16) {
        if (str == null) {
            return j16;
        }
        try {
            return str.length() <= 0 ? j16 : Long.decode(str).longValue();
        } catch (NumberFormatException e16) {
            j.f("Matrix.MatrixUtil", "parseLong error: " + e16.getMessage(), new Object[0]);
            return j16;
        }
    }

    public static String e(Exception exc) {
        StackTraceElement[] stackTrace = exc.getStackTrace();
        if (stackTrace == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder(exc.toString());
        for (int i16 = 2; i16 < stackTrace.length; i16++) {
            sb6.append('[');
            sb6.append(stackTrace[i16].getClassName());
            sb6.append(':');
            sb6.append(stackTrace[i16].getMethodName());
            sb6.append("(" + stackTrace[i16].getLineNumber() + ")]");
            sb6.append("\n");
        }
        return sb6.toString();
    }

    public static void f(String str, String str2) throws IOException {
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(new File(str2)), rv.f32703b));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        bufferedReader2.close();
                        return;
                    }
                    j.c(str, line, new Object[0]);
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = bufferedReader2;
                    try {
                        j.b(str, "printFileByLine failed e : " + th.getMessage(), new Object[0]);
                        if (bufferedReader != null) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    }
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
