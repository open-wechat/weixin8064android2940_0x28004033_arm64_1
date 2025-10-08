package da1;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionModuleInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import wk5.i0;

/* loaded from: classes8.dex */
public final class h0 {

    /* renamed from: a */
    public static final h0 f209386a = new h0();

    public static final Object a(List list, String pathOrModule, String str, boolean z16) {
        String[] strArrE;
        String[] strArr;
        String strD;
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(pathOrModule, "pathOrModule");
        h0 h0Var = f209386a;
        String[] strArrE2 = h0Var.e(pathOrModule);
        Iterator it = n0.D0(list, new g0()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            boolean z17 = false;
            if (next == null || (strD = h0Var.d(next)) == null || (strArrE = h0Var.e(strD)) == null) {
                strArrE = new String[0];
            }
            if (h0Var.f(strArrE2, strArrE)) {
                StringBuilder sb6 = new StringBuilder("findModule, hit module(independent:");
                if (next != null && h0Var.c(next)) {
                    z17 = true;
                }
                sb6.append(z17);
                sb6.append(") by name:");
                sb6.append(next != null ? h0Var.d(next) : null);
                sb6.append(", path:");
                sb6.append(pathOrModule);
                sb6.append(", message[ ");
                sb6.append(str);
                sb6.append(" ]");
                m2.j("Luggage.FULL.WxaRuntimeModularizingUtils", sb6.toString(), null);
                kotlin.jvm.internal.o.d(next);
                return next;
            }
            if (next != null) {
                if (next instanceof WxaAttributes$WxaVersionModuleInfo) {
                    strArr = ((WxaAttributes$WxaVersionModuleInfo) next).f73047h;
                } else {
                    if (!(next instanceof ModulePkgInfo)) {
                        throw new IllegalStateException("Only WxaAttributes.WxaVersionModuleInfo or ModulePkgInfo supported here.".toString());
                    }
                    strArr = ((ModulePkgInfo) next).aliases;
                }
                if (strArr != null) {
                    int length = strArr.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        String str2 = strArr[i16];
                        if (!(str2 == null || str2.length() == 0) && i0.w(pathOrModule, str2, false)) {
                            m2.j("Luggage.FULL.WxaRuntimeModularizingUtils", "findModule, hit module(independent:" + h0Var.c(next) + ") by alias:" + str2 + ", path:" + pathOrModule + ", message[ " + str + " ]", null);
                            return next;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        m2.j("Luggage.FULL.WxaRuntimeModularizingUtils", "findModule, return null with path:" + pathOrModule + ", message[ " + str + " ]", null);
        return null;
    }

    public static /* synthetic */ Object b(List list, String str, String str2, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return a(list, str, str2, z16);
    }

    public final boolean c(Object obj) {
        if (obj instanceof WxaAttributes$WxaVersionModuleInfo) {
            return ((WxaAttributes$WxaVersionModuleInfo) obj).f73045f;
        }
        if (obj instanceof ModulePkgInfo) {
            return ((ModulePkgInfo) obj).independent;
        }
        throw new IllegalStateException("Only WxaAttributes.WxaVersionModuleInfo or ModulePkgInfo supported here.".toString());
    }

    public final String d(Object obj) {
        if (obj instanceof WxaAttributes$WxaVersionModuleInfo) {
            return ((WxaAttributes$WxaVersionModuleInfo) obj).f73043d;
        }
        if (obj instanceof ModulePkgInfo) {
            return ((ModulePkgInfo) obj).name;
        }
        throw new IllegalStateException("Only WxaAttributes.WxaVersionModuleInfo or ModulePkgInfo supported here.".toString());
    }

    public final String[] e(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        int length = str.length();
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                i16 = 0;
                break;
            }
            if (str.charAt(i16) != '/') {
                break;
            }
            i16++;
        }
        int length2 = str.length();
        int length3 = str.length();
        while (true) {
            length3--;
            if (-1 >= length3 || str.charAt(length3) != '/') {
                break;
            }
            length2--;
        }
        String strSubstring = str.substring(i16, length2);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return (String[]) wk5.n0.b0(strSubstring, new String[]{"/"}, false, 0, 6, null).toArray(new String[0]);
    }

    public final boolean f(String[] strArr, String[] prefixArr) {
        kotlin.jvm.internal.o.g(strArr, "<this>");
        kotlin.jvm.internal.o.g(prefixArr, "prefixArr");
        if (strArr.length < prefixArr.length) {
            return false;
        }
        int length = prefixArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (!kotlin.jvm.internal.o.b(strArr[i16], prefixArr[i16])) {
                return false;
            }
        }
        return true;
    }
}
