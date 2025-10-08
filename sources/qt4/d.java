package qt4;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import vn.w1;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a */
    public static Boolean f340150a;

    /* renamed from: b */
    public static Boolean f340151b;

    /* renamed from: c */
    public static Boolean f340152c;

    /* renamed from: d */
    public static Boolean f340153d;

    /* JADX WARN: Removed duplicated region for block: B:85:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Exception while closing InputStream : %s"
            java.lang.String r1 = "Vendor.MIUI"
            java.lang.String r2 = "getprop "
            r3 = 0
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r5.append(r8)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.Process r2 = r4.exec(r2)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            if (r2 != 0) goto L23
            java.lang.String r2 = "get process null"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            return r3
        L23:
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            r2 = 1024(0x400, float:1.435E-42)
            r4.<init>(r5, r2)     // Catch: java.lang.Throwable -> L4d java.lang.Exception -> L4f
            java.lang.String r2 = r4.readLine()     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L76
            r4.close()     // Catch: java.lang.Exception -> L4b java.lang.Throwable -> L76
            r4.close()     // Catch: java.io.IOException -> L3e
            goto L4a
        L3e:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r8)
        L4a:
            return r2
        L4b:
            r2 = move-exception
            goto L51
        L4d:
            r8 = move-exception
            goto L78
        L4f:
            r2 = move-exception
            r4 = r3
        L51:
            java.lang.String r5 = "Unable to read sysprop %s Exception:%s"
            r6 = 2
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L76
            r7 = 0
            r6[r7] = r8     // Catch: java.lang.Throwable -> L76
            java.lang.String r8 = r2.getMessage()     // Catch: java.lang.Throwable -> L76
            r2 = 1
            r6[r2] = r8     // Catch: java.lang.Throwable -> L76
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r6)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L75
            r4.close()     // Catch: java.io.IOException -> L69
            goto L75
        L69:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r8)
        L75:
            return r3
        L76:
            r8 = move-exception
            r3 = r4
        L78:
            if (r3 == 0) goto L8a
            r3.close()     // Catch: java.io.IOException -> L7e
            goto L8a
        L7e:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
        L8a:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: qt4.d.a(java.lang.String):java.lang.String");
    }

    public static boolean b(int i16, String str, String str2, String str3) {
        if (i16 < Integer.parseInt(str)) {
            return false;
        }
        if (x8.D0(str2, "")) {
            if (c()) {
                if (!(x8.K0(str3) || Long.valueOf(a("ro.miui.version.code_time")).longValue() < Long.valueOf(str3).longValue())) {
                    return false;
                }
            }
        } else if (i16 > Integer.parseInt(str2)) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        if (f340152c == null) {
            String str = Build.MANUFACTURER;
            m2.j("Vendor.MIUI", "Build.MANUFACTURER = %s", str);
            if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("Xiaomi")) {
                f340152c = Boolean.FALSE;
            } else {
                f340152c = Boolean.TRUE;
            }
        }
        return f340152c.booleanValue();
    }

    public static boolean d() throws IOException {
        if (f340150a == null) {
            InputStream inputStreamE = null;
            try {
                try {
                    z7 z7Var = new z7(null, null, new File(Environment.getRootDirectory(), "build.prop").getPath(), null, null);
                    inputStreamE = w6.E(z7Var, a3.f199467a.o(z7Var, null));
                    Properties properties = new Properties();
                    properties.load(inputStreamE);
                    f340150a = Boolean.valueOf(properties.containsKey("ro.miui.ui.version.name"));
                } catch (Exception e16) {
                    m2.e("Vendor.MIUI", "e = %s, ** failed to fetch miui prop, assume we are not on miui. **", e16);
                    f340150a = Boolean.FALSE;
                    if (inputStreamE != null) {
                    }
                }
                if (inputStreamE != null) {
                    try {
                        inputStreamE.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th6) {
                if (inputStreamE != null) {
                    try {
                        inputStreamE.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th6;
            }
        }
        return f340150a.booleanValue();
    }

    public static boolean e() {
        if (f340151b == null) {
            String str = Build.MANUFACTURER;
            m2.j("Vendor.MIUI", "Build.MANUFACTURER = %s", str);
            if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("Xiaomi") && x8.D0(w1.a("ro.miui.ui.version.code"), "8")) {
                f340151b = Boolean.TRUE;
            } else {
                f340151b = Boolean.FALSE;
            }
        }
        return f340151b.booleanValue();
    }

    public static boolean f() {
        return false;
    }

    public static boolean g() {
        String str = Build.BRAND;
        return !x8.K0(str) && str.toLowerCase().contains("xiaomi");
    }
}
