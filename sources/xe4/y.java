package xe4;

import android.os.Environment;
import java.io.File;

/* loaded from: classes8.dex */
public abstract class y {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.lang.String r5) throws java.io.IOException {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2b
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L2b
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L29
            int r2 = r1.available()     // Catch: java.lang.Throwable -> L29
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L29
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2d
        L13:
            int r3 = r1.read(r2)     // Catch: java.lang.Throwable -> L2d
            if (r3 < 0) goto L1e
            r4 = 0
            r5.write(r2, r4, r3)     // Catch: java.lang.Throwable -> L2d
            goto L13
        L1e:
            byte[] r0 = r5.toByteArray()     // Catch: java.lang.Throwable -> L2d
            r5.close()     // Catch: java.io.IOException -> L25
        L25:
            r1.close()     // Catch: java.io.IOException -> L35
            goto L35
        L29:
            r5 = r0
            goto L2d
        L2b:
            r5 = r0
            r1 = r5
        L2d:
            if (r5 == 0) goto L32
            r5.close()     // Catch: java.io.IOException -> L32
        L32:
            if (r1 == 0) goto L35
            goto L25
        L35:
            if (r0 == 0) goto L38
            goto L3e
        L38:
            java.lang.String r5 = ""
            byte[] r0 = r5.getBytes()
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xe4.y.a(java.lang.String):byte[]");
    }

    public static String b() {
        byte[] bArrA;
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + Environment.DIRECTORY_DOWNLOADS + "/.tmfs/sk_g.dat");
        return (!file.exists() || (bArrA = a(file.getAbsolutePath())) == null || bArrA.length <= 0) ? "" : new String(bArrA);
    }

    public static String c() {
        byte[] bArrA;
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/com.tencent.qqpimsecure_TMF_4_C/files/sk_g.dat");
        return (file.exists() && (bArrA = a(file.getAbsolutePath())) != null && bArrA.length > 0) ? new String(bArrA) : "";
    }
}
