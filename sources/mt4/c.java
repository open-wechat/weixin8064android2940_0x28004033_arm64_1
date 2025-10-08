package mt4;

import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.util.Locale;
import rd5.t0;

/* loaded from: classes6.dex */
public abstract class c {
    public static String a(String str) {
        return d() + String.format(Locale.US, "%s%d.%s", "mmexport", Long.valueOf(System.currentTimeMillis()), str);
    }

    public static String b(String str) {
        if (Build.VERSION.SDK_INT > 29) {
            return a(str);
        }
        return vj0.b.r() + String.format(Locale.US, "%s%d.%s", "mmexport", Long.valueOf(System.currentTimeMillis()), str);
    }

    public static String c(String str) {
        String canonicalPath;
        if (x8.K0(str)) {
            return "";
        }
        try {
            canonicalPath = new File(str).getCanonicalPath();
        } catch (Throwable unused) {
            canonicalPath = str;
        }
        int length = canonicalPath.startsWith(vj0.b.e0()) ? vj0.b.e0().length() : canonicalPath.startsWith(vj0.b.Z()) ? vj0.b.Z().length() : -1;
        if (length < 0) {
            return str;
        }
        String strSubstring = str.substring(length);
        return (strSubstring.startsWith("/") ? "/sdcard" : "/sdcard/").concat(strSubstring);
    }

    public static String d() {
        String strM = vj0.b.m();
        m2.j("Luggage.AndroidMediaUtil", "getSysCameraDirPath: " + strM, null);
        return strM;
    }

    public static String e() {
        String strF0 = vj0.b.f0();
        String absolutePath = strF0.startsWith(vj0.b.e0()) ? new File(strF0).getParentFile().getParentFile().getParentFile().getAbsolutePath() : vj0.b.Z();
        try {
            absolutePath = new File(absolutePath).getCanonicalPath();
        } catch (Throwable unused) {
        }
        String strI = w6.i(d(), true);
        int iIndexOf = strI.indexOf(absolutePath);
        if (iIndexOf < 0) {
            return strI;
        }
        String strSubstring = strI.substring(iIndexOf + absolutePath.length());
        return strSubstring.startsWith("/") ? "/sdcard".concat(strSubstring) : "/sdcard/".concat(strSubstring);
    }

    public static void f(String str, Context context) {
        x1 x1VarM;
        if (x8.K0(str)) {
            return;
        }
        String strI = w6.i(str, false);
        if (strI != null) {
            z7 z7VarA = z7.a(strI);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null && x1VarM.f199922f) {
                m2.e("Luggage.AndroidMediaUtil", "refreshMediaScanner error for path isDirectory.%s", strI);
                return;
            }
            try {
                h(context, strI);
            } catch (Throwable th6) {
                m2.n("Luggage.AndroidMediaUtil", th6, "Cannot update media database", new Object[0]);
            }
            try {
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", i1.b(context, new r6(z7.a(strI)))));
            } catch (Exception e16) {
                m2.n("Luggage.AndroidMediaUtil", e16, "", new Object[0]);
            }
        }
        m2.j("Luggage.AndroidMediaUtil", "refreshing media scanner on path=%s", str);
        if (Build.VERSION.SDK_INT <= 28) {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", i1.b(context, new r6(z7.a(str)))).addFlags(1));
            m2.j("Luggage.AndroidMediaUtil", "refreshing media scanner on path=%s", str);
        } else {
            try {
                MediaScannerConnection.scanFile(context.getApplicationContext(), new String[]{strI}, new String[]{g.c(str)}, null);
            } catch (Throwable th7) {
                m2.e("Luggage.AndroidMediaUtil", "refresh by MediaScannerConnection, path = %s, thr = %s", str, th7);
            }
        }
    }

    public static void g(String str, Context context) {
        ((t0) t0.f344539d).g(new b(str, context));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x004c A[Catch: all -> 0x0187, TryCatch #2 {all -> 0x0187, blocks: (B:88:0x0005, B:91:0x000c, B:94:0x0025, B:98:0x0038, B:108:0x004c, B:110:0x0066, B:124:0x00ca, B:128:0x00d3, B:130:0x00d9, B:132:0x00df, B:137:0x00ed, B:139:0x00f3, B:141:0x00fb, B:143:0x010c, B:144:0x011f, B:133:0x00e2, B:135:0x00e8, B:136:0x00eb, B:148:0x012a, B:151:0x0137, B:153:0x0141, B:154:0x0150, B:158:0x0160, B:157:0x015b, B:112:0x006e, B:119:0x0085, B:115:0x0076, B:118:0x007d, B:102:0x0041, B:103:0x0044, B:105:0x0046, B:120:0x008d, B:122:0x0093, B:123:0x00c6), top: B:164:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(android.content.Context r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mt4.c.h(android.content.Context, java.lang.String):void");
    }
}
