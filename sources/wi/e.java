package wi;

import android.os.Process;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import oh5.l;
import org.json.JSONObject;
import wk5.i0;
import wk5.n0;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: a */
    public static final e f392165a = new e();

    public static final String a(Map dict) {
        o.g(dict, "dict");
        try {
            String string = new JSONObject(dict).toString();
            o.f(string, "toString(...)");
            return i0.r(string, ",", ";", false);
        } catch (Exception e16) {
            m2.n("Matrix.MatrixReportUtils", e16, "json error", new Object[0]);
            return e16.getMessage();
        }
    }

    public static final String c(long j16, String pattern) {
        o.g(pattern, "pattern");
        if (j16 > 0) {
            String str = new SimpleDateFormat(pattern, Locale.getDefault()).format(new Date(j16));
            o.f(str, "format(...)");
            return str;
        }
        return j16 + "ms";
    }

    public static /* synthetic */ String d(long j16, String str, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = TimeUtil.YYYY2MM2DD_HH1MM1SS;
        }
        return c(j16, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String e(android.content.Context r6) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r6, r0)
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L88
            java.lang.String r2 = r6.getPackageName()
            android.content.pm.InstallSourceInfo r2 = r0.getInstallSourceInfo(r2)
            r3 = 34
            r4 = 1
            r5 = 0
            if (r1 < r3) goto L38
            java.lang.String r1 = r2.getUpdateOwnerPackageName()
            if (r1 == 0) goto L30
            int r1 = r1.length()
            if (r1 <= 0) goto L2b
            r1 = r4
            goto L2c
        L2b:
            r1 = r5
        L2c:
            if (r1 != r4) goto L30
            r1 = r4
            goto L31
        L30:
            r1 = r5
        L31:
            if (r1 == 0) goto L38
            java.lang.String r6 = r2.getUpdateOwnerPackageName()
            return r6
        L38:
            java.lang.String r1 = r2.getOriginatingPackageName()
            if (r1 == 0) goto L4b
            int r1 = r1.length()
            if (r1 <= 0) goto L46
            r1 = r4
            goto L47
        L46:
            r1 = r5
        L47:
            if (r1 != r4) goto L4b
            r1 = r4
            goto L4c
        L4b:
            r1 = r5
        L4c:
            if (r1 == 0) goto L53
            java.lang.String r6 = r2.getOriginatingPackageName()
            return r6
        L53:
            java.lang.String r1 = r2.getInstallingPackageName()
            if (r1 == 0) goto L66
            int r1 = r1.length()
            if (r1 <= 0) goto L61
            r1 = r4
            goto L62
        L61:
            r1 = r5
        L62:
            if (r1 != r4) goto L66
            r1 = r4
            goto L67
        L66:
            r1 = r5
        L67:
            if (r1 == 0) goto L6e
            java.lang.String r6 = r2.getInstallingPackageName()
            return r6
        L6e:
            java.lang.String r1 = r2.getInitiatingPackageName()
            if (r1 == 0) goto L80
            int r1 = r1.length()
            if (r1 <= 0) goto L7c
            r1 = r4
            goto L7d
        L7c:
            r1 = r5
        L7d:
            if (r1 != r4) goto L80
            goto L81
        L80:
            r4 = r5
        L81:
            if (r4 == 0) goto L88
            java.lang.String r6 = r2.getInitiatingPackageName()
            return r6
        L88:
            java.lang.String r6 = r6.getPackageName()
            java.lang.String r6 = r0.getInstallerPackageName(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: wi.e.e(android.content.Context):java.lang.String");
    }

    public static final boolean f(String name, int i16) {
        o.g(name, "name");
        if (i16 == Process.myPid()) {
            return false;
        }
        String str = z.f51272c;
        if (!o.b(name, str) && !i0.l(name, "_fake", false)) {
            o.d(str);
            if (!i0.l(str, name, false)) {
                if (!i0.w(name, a3.f181961b + ':', false)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String h(java.lang.String r4, int r5, boolean r6) {
        /*
            java.lang.String r0 = "name"
            kotlin.jvm.internal.o.g(r4, r0)
            r0 = 0
            if (r5 <= 0) goto L1c
            boolean r1 = f(r4, r5)
            if (r1 == 0) goto L1c
            java.lang.String r5 = "_fake"
            boolean r6 = wk5.i0.l(r4, r5, r0)
            if (r6 == 0) goto L17
            return r4
        L17:
            java.lang.String r4 = r4.concat(r5)
            return r4
        L1c:
            java.lang.String r1 = "Thread-"
            if (r5 <= 0) goto L44
            boolean r2 = wk5.i0.w(r4, r1, r0)
            if (r2 == 0) goto L44
            oh5.g r2 = nh.c.f311206a
            oh5.g r2 = nh.c.f311206a
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = (java.util.Map) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L44
            kotlin.jvm.internal.o.d(r2)
            goto L45
        L44:
            r2 = r4
        L45:
            if (r6 == 0) goto Lb8
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 != 0) goto Lb8
            java.lang.String r6 = "[GT]ColdPool#"
            boolean r6 = wk5.n0.y(r2, r6, r0)
            if (r6 == 0) goto L58
            java.lang.String r4 = "[GT]ColdPool"
            return r4
        L58:
            java.lang.String r6 = "[GT]HotPool#"
            boolean r6 = wk5.n0.y(r2, r6, r0)
            if (r6 == 0) goto L63
            java.lang.String r4 = "[GT]HotPool"
            return r4
        L63:
            java.lang.String r6 = "TPDecoder#"
            boolean r6 = wk5.i0.w(r2, r6, r0)
            if (r6 == 0) goto L6e
            java.lang.String r4 = "TPDecoder"
            return r4
        L6e:
            java.lang.String r6 = "mars::"
            boolean r6 = wk5.n0.y(r2, r6, r0)
            if (r6 == 0) goto L79
            java.lang.String r4 = "mars::xxx"
            return r4
        L79:
            boolean r6 = wk5.i0.w(r2, r1, r0)
            if (r6 == 0) goto L82
            java.lang.String r4 = "Thread-xxx"
            return r4
        L82:
            java.lang.String r6 = "Binder:"
            boolean r6 = wk5.i0.w(r2, r6, r0)
            if (r6 == 0) goto L8d
            java.lang.String r4 = "Binder:xxx"
            return r4
        L8d:
            java.lang.String r6 = "wc_srvinit_"
            boolean r6 = wk5.i0.w(r2, r6, r0)
            if (r6 == 0) goto L9a
            java.lang.String r4 = "wc_srvinit_xxx"
            return r4
        L9a:
            java.lang.String r6 = "JSAdBrandSer#"
            boolean r1 = wk5.i0.w(r2, r6, r0)
            if (r1 == 0) goto La3
            return r6
        La3:
            java.lang.String r6 = "JSBrandServi#"
            boolean r1 = wk5.i0.w(r2, r6, r0)
            if (r1 == 0) goto Lac
            return r6
        Lac:
            java.lang.String r6 = ".raster"
            boolean r6 = wk5.i0.l(r2, r6, r0)
            if (r6 == 0) goto Lb8
            java.lang.String r4 = "xxx.raster"
            return r4
        Lb8:
            rg.q3 r6 = rg.q3.f345378a
            java.lang.String r4 = r6.b(r4, r5)
            if (r4 == 0) goto Lcd
            int r5 = r4.length()
            r6 = 1
            if (r5 <= 0) goto Lc9
            r5 = r6
            goto Lca
        Lc9:
            r5 = r0
        Lca:
            if (r5 != r6) goto Lcd
            r0 = r6
        Lcd:
            if (r0 == 0) goto Ld0
            return r4
        Ld0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: wi.e.h(java.lang.String, int, boolean):java.lang.String");
    }

    public static final String k(String input) {
        o.g(input, "input");
        List listB0 = n0.b0(input, new String[]{"\n", "\t"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            String className = (String) obj;
            o.g(className, "className");
            boolean z16 = false;
            if (!i0.w(className, "android.", false) && !i0.w(className, "androidx.", false) && !i0.w(className, "java.", false) && !i0.w(className, "dalvik.", false) && !i0.w(className, "$Proxy", false)) {
                z16 = true;
            }
            if (z16) {
                arrayList.add(obj);
            }
        }
        return ph5.n0.e0(arrayList, "\n", null, null, 0, null, null, 62, null);
    }

    public final l b(String stackLine) {
        int i16;
        o.g(stackLine, "stackLine");
        String string = n0.q0(stackLine).toString();
        int I = n0.I(string, "(", 0, false, 6, null);
        if (I < 0) {
            return null;
        }
        String strSubstring = string.substring(0, I);
        o.f(strSubstring, "substring(...)");
        int iM = n0.M(strSubstring, ".", 0, false, 6, null);
        if (iM < 0 || (i16 = iM + 1) >= strSubstring.length()) {
            return null;
        }
        String strSubstring2 = strSubstring.substring(i16);
        o.f(strSubstring2, "substring(...)");
        int i17 = i0.w(strSubstring, "at ", false) ? 3 : 0;
        if (i17 >= iM) {
            return null;
        }
        String strSubstring3 = strSubstring.substring(i17, iM);
        o.f(strSubstring3, "substring(...)");
        return new l(strSubstring3, strSubstring2);
    }

    public final boolean g(String tag, int i16, di5.a block) {
        o.g(tag, "tag");
        o.g(block, "block");
        if (!j(i16)) {
            if (!v9.f182561c || m2.g() > 1) {
                return false;
            }
            return true;
        }
        m2.j(tag, "SAMPLING(1/" + i16 + "): " + ((String) block.invoke()), null);
        return true;
    }

    public final Map i(String category, Map extra, di5.l lVar) {
        o.g(category, "category");
        o.g(extra, "extra");
        Object linkedHashMap = extra.get(category);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            extra.put(category, linkedHashMap);
        }
        Map mapC = m0.c(linkedHashMap);
        if (lVar != null) {
            lVar.invoke(mapC);
        }
        return mapC;
    }

    public final boolean j(int i16) {
        if (i16 > 0) {
            return i16 == 1 || System.currentTimeMillis() % ((long) i16) == 0;
        }
        throw new IllegalArgumentException("sampling base must be greater than 0!");
    }
}
