package le3;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Process;
import com.tencent.mm.app.z2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import rd5.t0;
import rd5.u0;
import rg0.j1;

/* loaded from: classes11.dex */
public class d0 implements ke3.c {

    /* renamed from: d, reason: collision with root package name */
    public static final String f297984d = ke3.b.a("\u0094\u00b3\u00b8\u00a6\u00ba\u009b\u00a4\u00b7\u00ff\u009c\u00b6\u00bb\u0098\u00be\u00a3\u00a7\u00a8\u00ae\u008d\u00ad\u00a9\u00a3\u008b\u00af\u00a6\u00ab\u00a0");

    /* renamed from: e, reason: collision with root package name */
    public static final String f297985e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f297986f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f297987g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f297988h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f297989i;

    /* renamed from: m, reason: collision with root package name */
    public static final List f297990m;

    static {
        String strA = ke3.b.a("\u00fd\u00b9\u00bd\u00a2\u00a0\u00a9\u00ad\u008c\u00a2\u00a8\u00a0\u00b5\u00e9\u00a6\u00a8\u00ae\u00a6");
        f297985e = strA;
        f297986f = strA + ke3.b.a("\u00e9\u00b0\u00a0\u00b6\u00ab");
        f297987g = strA + ke3.b.a("\u00ea\u00b7\u00b2\u00bf\u00ae\u00a0\u00af\u00a6");
        f297988h = strA + ke3.b.a("\u00e8\u00a2\u00ad\u00a0\u00ab\u00af");
        f297989i = ke3.b.a("\u00ee\u00b1\u00a3\u00a8");
        ArrayList arrayList = new ArrayList(16);
        f297990m = arrayList;
        arrayList.add(new r());
        arrayList.add(new s());
        arrayList.add(new t());
        arrayList.add(new u());
        arrayList.add(new v());
        arrayList.add(new w());
    }

    public static void a(String str, String str2, boolean z16) {
        i(str, str2, z16, 12347);
    }

    public static r6 e() {
        return b.c(ke3.b.a("\u00ae\u00b0\u00b9\u00ba\u009c") + System.currentTimeMillis() + "." + Process.myPid(), f297989i);
    }

    public static String[] f(String str) {
        int iIndexOf = str.indexOf(64);
        if (iIndexOf < 0) {
            return null;
        }
        String[] strArrSplit = str.substring(iIndexOf + 1, str.length() - 1).toLowerCase(Locale.ENGLISH).split("\\s*;\\s*");
        String str2 = a3.f181961b;
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            if (strArrSplit[i16].equals("mm")) {
                strArrSplit[i16] = str2;
            } else {
                strArrSplit[i16] = str2 + ":" + strArrSplit[i16];
            }
        }
        return strArrSplit;
    }

    public static String g(String str) {
        String strReplaceAll = str.replaceAll(h("app_base"), b.e().q()).replaceAll(h("app_data"), vj0.b.Y()).replaceAll(h("ext_data"), vj0.b.f0()).replaceAll(h("abi"), com.tencent.mm.sdk.platformtools.z.f182626k ? "arm64-v8a" : "armeabi-v7a").replaceAll(h("arch"), com.tencent.mm.sdk.platformtools.z.f182626k ? "arm64" : "arm").replaceAll(h("lib_arch"), com.tencent.mm.sdk.platformtools.z.f182626k ? "lib64" : ShareConstants.SO_PATH);
        String strI = w6.i(q7.b("flutterPrivate/profiler"), true);
        String strH = h("flutter_profiler");
        if (strI == null) {
            strI = "";
        }
        return new File(strReplaceAll.replaceAll(strH, strI)).getCanonicalPath();
    }

    public static String h(String str) {
        return "(?<![$\\\\])\\$\\{" + str.replaceAll("\\$", "\\\\$").replaceAll("\\{", "\\\\{").replaceAll("\\}", "\\\\}").replaceAll("\\.", "\\\\.").replaceAll("\\?", "\\\\?").replaceAll("\\*", "\\\\*") + "\\}";
    }

    public static void i(String str, String str2, boolean z16, int i16) {
        try {
            z2.c(str2, i16, j1.b().h(), str, null, new x(z16));
        } catch (Throwable th6) {
            m2.n(f297984d, th6, "Failure.", new Object[0]);
        }
    }

    @Override // ke3.c
    public String b() {
        return f297985e;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0010  */
    @Override // ke3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.util.Map r11) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: le3.d0.c(java.util.Map):void");
    }

    @Override // ke3.c
    public void d() {
        b0 b0Var = new b0(null);
        Context context = a3.f181960a;
        try {
            IntentFilter intentFilter = new IntentFilter(b0.f297972a);
            if (eo.h.a(33)) {
                context.registerReceiver(b0Var, intentFilter, y9.a(), null);
            } else {
                context.registerReceiver(b0Var, intentFilter, y9.a(), null, 4);
            }
        } catch (Throwable th6) {
            m2.n(f297984d, th6, "Explained by code.", new Object[0]);
        }
        u0 u0Var = t0.f344539d;
        z zVar = new z(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.t(zVar, 10000L, null);
    }
}
