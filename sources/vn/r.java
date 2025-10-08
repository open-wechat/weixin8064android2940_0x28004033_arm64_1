package vn;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.BufferedReader;
import java.io.FileReader;

/* loaded from: classes8.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f384904a = -1;

    public static int a() {
        if (f384904a <= 0) {
            synchronized (r.class) {
                if (f384904a <= 0) {
                    return b();
                }
            }
        }
        return f384904a;
    }

    public static int b() {
        int i16 = t.g() ? 7 : t.f() ? 3 : 1;
        u uVar = v1.f384933a;
        boolean z16 = uVar.f384915a;
        if (z16 && uVar.f384917c == 0) {
            i16 &= -3;
        }
        if (z16 && uVar.f384916b == 0) {
            i16 &= -5;
        }
        int iD = t.d();
        if (iD > 16) {
            iD = 15;
        } else if (iD < 1) {
            iD = 1;
        }
        int iO = x8.O(e(), 0) / 1000;
        m2.j("MicroMsg.CpuChecker", "nCores: " + iD + ", nFreq: " + iO, null);
        if (iD >= 8) {
            iO *= 5;
        } else if (iD >= 4) {
            iO *= 2;
        } else if (iD > 1) {
            iO = (iO * 3) >> 1;
        }
        int i17 = iO / 100;
        if (i17 > 200) {
            i17 = 200;
        } else if (i17 < 5) {
            i17 = 5;
        }
        f384904a = (((iD << 4) + i16) << 8) + ((i17 > 5 || iD < 4) ? i17 : 15);
        return f384904a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] c() throws java.io.IOException {
        /*
            int r0 = vn.t.d()
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r0) goto L91
            r1[r3] = r2
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "/sys/devices/system/cpu/cpu"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r5 = "/cpufreq/cpuinfo_max_freq"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "e = "
            java.lang.String r6 = "MicroMsg.CpuChecker"
            boolean r7 = android.text.TextUtils.isEmpty(r4)
            r8 = 0
            if (r7 == 0) goto L2b
            goto L68
        L2b:
            java.io.RandomAccessFile r7 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L4c
            java.lang.String r9 = "r"
            r7.<init>(r4, r9)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r4 = r7.readLine()     // Catch: java.lang.Throwable -> L4d
            r7.close()     // Catch: java.lang.Exception -> L3a
            goto L4a
        L3a:
            r7 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r5)
            r9.append(r7)
            java.lang.String r5 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r5, r8)
        L4a:
            r8 = r4
            goto L68
        L4c:
            r7 = r8
        L4d:
            java.lang.String r4 = "cat file fail"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r4, r8)     // Catch: java.lang.Throwable -> L79
            if (r7 == 0) goto L68
            r7.close()     // Catch: java.lang.Exception -> L58
            goto L68
        L58:
            r4 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r5)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r8)
        L68:
            boolean r4 = android.text.TextUtils.isEmpty(r8)
            if (r4 != 0) goto L76
            int r4 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Exception -> L76
            int r4 = r4 / 1000
            r1[r3] = r4     // Catch: java.lang.Exception -> L76
        L76:
            int r3 = r3 + 1
            goto L8
        L79:
            r0 = move-exception
            if (r7 == 0) goto L90
            r7.close()     // Catch: java.lang.Exception -> L80
            goto L90
        L80:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r8)
        L90:
            throw r0
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vn.r.c():int[]");
    }

    public static String d() throws Throwable {
        Throwable th6;
        BufferedReader bufferedReader;
        Exception e16;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"));
            } catch (Exception e17) {
                bufferedReader = null;
                e16 = e17;
            } catch (Throwable th7) {
                th6 = th7;
                x8.v1(null);
                throw th6;
            }
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    throw new NullPointerException("null was returned while reading scaling_cur_freq.");
                }
                String strTrim = line.trim();
                x8.v1(bufferedReader);
                return strTrim;
            } catch (Exception e18) {
                e16 = e18;
                m2.n("MicroMsg.CpuChecker", e16, "unexpected exception occurred.", new Object[0]);
                x8.v1(bufferedReader);
                return "0";
            }
        } catch (Throwable th8) {
            th6 = th8;
            x8.v1(null);
            throw th6;
        }
    }

    public static String e() {
        BufferedReader bufferedReader;
        Throwable th6;
        try {
            bufferedReader = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));
        } catch (Throwable th7) {
            bufferedReader = null;
            th6 = th7;
        }
        try {
            String line = bufferedReader.readLine();
            if (line != null) {
                return line.trim();
            }
            throw new NullPointerException("null was returned while reading cpuinfo_max_freq.");
        } catch (Throwable th8) {
            th6 = th8;
            try {
                m2.n("MicroMsg.CpuChecker", th6, "unexpected exception occurred.", new Object[0]);
                return "0";
            } finally {
                x8.v1(bufferedReader);
            }
        }
    }
}
