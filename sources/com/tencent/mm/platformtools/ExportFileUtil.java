package com.tencent.mm.platformtools;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y6;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import ie0.a;
import iw1.d0;
import iw1.e0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import mt4.c;
import oy1.e;
import pp4.a0;
import pp4.u;
import rd5.t0;
import u3.j;
import vj0.b;
import yy0.w;
import yy0.x;

/* loaded from: classes6.dex */
public final class ExportFileUtil {

    /* renamed from: a */
    public static final Executor f68221a;

    static {
        e0 e0Var;
        try {
            e0Var = (e0) n0.c(e0.class);
        } catch (Throwable th6) {
            m2.n("MicroMsg.ExportFileUtil", th6, "", new Object[0]);
        }
        int iSa = e0Var != null ? ((e) e0Var).sa(d0.clicfg_media_exporting_async, 1) : 0;
        String str = z.f182616a;
        boolean z16 = iSa != 0;
        if (z16) {
            f68221a = new w();
        }
        m2.j("MicroMsg.ExportFileUtil", "res update cliCfg = " + iSa + ", exportingAsync = " + z16, null);
    }

    public static void a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            ((t0) t0.f344539d).B(runnable);
        }
    }

    public static String b(Context context, String str, String str2) {
        m2.j("MicroMsg.ExportFileUtil", "[+] Called exportImage, src: %s", str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        arrayList.add(context);
        Object obj = new Object();
        Collections.reverse(arrayList);
        return (String) a.k(obj, arrayList.toArray(), "com/tencent/mm/platformtools/ExportFileUtil", "exportImage", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "com/tencent/mm/platformtools/ExportFileUtil", "exportImageImpl", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0279 A[Catch: Exception -> 0x0348, TRY_LEAVE, TryCatch #7 {Exception -> 0x0348, blocks: (B:311:0x0273, B:313:0x0279, B:317:0x0282, B:319:0x028c, B:320:0x02a6, B:324:0x02b5, B:327:0x02bd, B:328:0x02e6, B:332:0x02fd, B:334:0x0307, B:335:0x0321, B:323:0x02af), top: B:384:0x0273 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x03b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(android.content.Context r26, java.lang.String r27, java.lang.String r28, com.tencent.mm.sdk.platformtools.c7 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.platformtools.ExportFileUtil.c(android.content.Context, java.lang.String, java.lang.String, com.tencent.mm.sdk.platformtools.c7):java.lang.String");
    }

    public static String d(Context context, String str, String str2, c7 c7Var) {
        m2.j("MicroMsg.ExportFileUtil", "[+] Called exportVideo, src: %s", str);
        try {
            if (TextUtils.isEmpty(str2)) {
                str2 = c.b("mp4");
            }
            w6.v(w6.s(str2));
            if (y6.c(context, str, str2, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, c7Var)) {
                return str2;
            }
            return null;
        } catch (Throwable th6) {
            m2.n("MicroMsg.ExportFileUtil", th6, "exportVideoImpl fail", new Object[0]);
            return null;
        }
    }

    public static void e(Context context, Callable callable, f4.a aVar) {
        h(context, new yy0.d0(callable, aVar));
    }

    private static String exportImageImpl(Context context, String str, String str2) {
        return c(context, str, str2, null);
    }

    private static String exportToPublicDownloadDirImpl(Context context, String str) {
        String strF = f(str);
        z7 z7VarA = z7.a(str);
        boolean z16 = false;
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        r6 r6Var = new r6(strF);
        r6 r6Var2 = r6Var;
        int i16 = 2;
        while (r6Var2.m()) {
            r6 r6VarR = r6Var.r();
            StringBuilder sb6 = new StringBuilder();
            int iLastIndexOf2 = strSubstring.lastIndexOf(46);
            sb6.append(iLastIndexOf2 < 0 ? strSubstring : strSubstring.substring(0, iLastIndexOf2));
            sb6.append("(");
            sb6.append(i16);
            sb6.append(")");
            int iLastIndexOf3 = strSubstring.lastIndexOf(46);
            sb6.append(iLastIndexOf3 < 0 ? "" : strSubstring.substring(iLastIndexOf3));
            r6Var2 = new r6(r6VarR, sb6.toString());
            i16++;
        }
        if (i16 > 2) {
            m2.s("MicroMsg.ExportFileUtil", "[!] dest file [%s] exists, rename to [%s]", r6Var2.o(), r6Var2.o());
        }
        r6Var2.r().H();
        m2.j("MicroMsg.ExportFileUtil", "[+] Called exportToPublicDownloadDir, src: %s, dest: %s", str, strF);
        boolean zC = Build.VERSION.SDK_INT >= 29 ? y6.c(context, str, strF, MediaStore.Downloads.EXTERNAL_CONTENT_URI, null) : y6.c(context, str, strF, null, null);
        if (zC) {
            z16 = zC;
        } else {
            try {
                if (w6.d(str, strF, false) >= 0) {
                    zC = w6.k(strF);
                    z16 = zC;
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.ExportFileUtil", th6, "[-] Exception ocurred.", new Object[0]);
            }
        }
        if (z16) {
            return strF;
        }
        return null;
    }

    private static String exportVideoImpl(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = c.b("mp4");
        }
        w6.v(w6.s(str2));
        if (y6.c(context, str, str2, MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null)) {
            return str2;
        }
        return null;
    }

    public static String f(String str) {
        File file;
        String absolutePath;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        synchronized (b.class) {
            try {
                file = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            } catch (Throwable th6) {
                m2.n("MicroMsg.CConstants", th6, "[-] Fail to get public download path from system.", new Object[0]);
                file = null;
            }
            if (file == null) {
                file = new File(b.Z(), Environment.DIRECTORY_DOWNLOADS);
            }
            File file2 = new File(file, b.d0());
            try {
                absolutePath = file2.getCanonicalPath();
            } catch (Throwable unused) {
                absolutePath = file2.getAbsolutePath();
            }
        }
        return new r6(absolutePath, strSubstring).o();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String g(java.lang.String r4) {
        /*
            r0 = 0
            java.lang.String r1 = com.tencent.mm.vfs.w6.o(r4)     // Catch: java.lang.Exception -> L28
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)     // Catch: java.lang.Exception -> L26
            if (r2 != 0) goto L1d
            java.lang.String r2 = "pic"
            boolean r2 = r1.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L26
            if (r2 != 0) goto L1d
            java.lang.String r2 = "pic_hd"
            boolean r2 = r1.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L26
            if (r2 == 0) goto L41
        L1d:
            java.lang.String r4 = mt4.g.d(r4)     // Catch: java.lang.Exception -> L26
            java.lang.String r1 = mt4.g.a(r4)     // Catch: java.lang.Exception -> L26
            goto L41
        L26:
            r4 = move-exception
            goto L2a
        L28:
            r4 = move-exception
            r1 = r0
        L2a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getDestImagePath err: "
            r2.<init>(r3)
            java.lang.String r4 = r4.getMessage()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            java.lang.String r2 = "MicroMsg.ExportFileUtil"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r4, r0)
        L41:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r4 == 0) goto L49
            java.lang.String r1 = "jpg"
        L49:
            java.lang.String r4 = mt4.c.a(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.platformtools.ExportFileUtil.g(java.lang.String):java.lang.String");
    }

    public static void h(Context context, f4.a aVar) {
        m2.j("MicroMsg.ExportFileUtil", "[+] Called checkStoragePermission, ctx: %s", context);
        boolean z16 = true;
        if (Build.VERSION.SDK_INT < 29) {
            byte[] bArr = a0.f329704a;
            if (!(j.a(a3.f181960a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
                z16 = false;
            }
        }
        if (z16) {
            m2.j("MicroMsg.ExportFileUtil", "[+] hasPermission = true", null);
            aVar.accept(Boolean.TRUE);
        } else if (context instanceof Activity) {
            m2.j("MicroMsg.ExportFileUtil", "requestPermission", null);
            u.j(context, 241, new x(aVar), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, "", "");
        } else {
            m2.e("MicroMsg.ExportFileUtil", "[-] Context [%s] is not an ui context, regard as user denied since we can't ask him.", null);
            aVar.accept(Boolean.FALSE);
        }
    }

    public static void i(Context context, String str) {
        yy0.z zVar = new yy0.z(context, str);
        if (Looper.myLooper() != null) {
            zVar.run();
        } else {
            ((t0) t0.f344539d).D(zVar);
        }
    }
}
