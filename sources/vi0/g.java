package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import pp2.b5;
import wq4.dl1;
import wq4.el1;

/* loaded from: classes9.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f381984a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static LinkedList f381985b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f381986c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f381987d;

    static {
        rh.i.f345935c.c(new e());
    }

    public static final String c(String str, String str2, boolean z16) {
        int I = wk5.n0.I(str, str2, 0, false, 6, null);
        if (I == -1) {
            return str;
        }
        if (z16) {
            String strSubstring = str.substring(0, I);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            return strSubstring;
        }
        int length = I + str2.length();
        if (length >= str.length()) {
            return str;
        }
        String strSubstring2 = str.substring(length, str.length());
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    public static final String d(List list, String str) {
        if (str.length() == 0) {
            String str2 = (String) ph5.n0.X(list);
            return str2 == null ? "" : str2;
        }
        int iIndexOf = list.indexOf(str);
        return (iIndexOf <= -1 || iIndexOf >= list.size() - 1) ? "" : (String) list.get(iIndexOf + 1);
    }

    public final void a() {
        m2.j("LiveBackUpUtil", "fetchCdnIp serviceReject:" + f381987d, null);
        if (f381987d) {
            return;
        }
        f381986c = true;
        dl1 dl1Var = new dl1();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 8260;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetcdnip";
        lVar.f66574a = dl1Var;
        lVar.f66575b = new el1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) bv4.n0.c(b5.class))).aa();
        iVarAa.k(oVarA);
        iVarAa.j().K(f.f381982a);
    }

    public final List b(String str) {
        String strC = c(str, "?", true);
        if (!(strC.length() > 0)) {
            strC = null;
        }
        if (strC == null) {
            return null;
        }
        String strC2 = c(strC, "://", false);
        String str2 = strC2.length() > 0 ? strC2 : null;
        if (str2 == null) {
            return null;
        }
        return wk5.n0.b0(str2, new String[]{"/"}, false, 0, 6, null);
    }

    public final void e(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j("LiveBackUpUtil", "resetCdnIp ".concat(source), null);
        f381987d = false;
        LinkedList linkedList = f381985b;
        if (linkedList != null) {
            linkedList.clear();
        }
    }

    public final void f() {
        if (f381986c) {
            return;
        }
        LinkedList linkedList = f381985b;
        if (linkedList == null || linkedList.isEmpty()) {
            a();
        }
    }
}
