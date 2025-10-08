package rn0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import tw4.u7;
import wq4.jl0;
import wq4.lm0;

/* loaded from: classes7.dex */
public abstract class f0 {

    /* renamed from: a */
    public static final rj.j f347272a = new rj.l(50);

    /* renamed from: b */
    public static final ConcurrentHashMap f347273b = new ConcurrentHashMap(50);

    public static String a(String str, int i16, int i17, int i18) {
        return b(str, i16, i17, i18, null, "");
    }

    public static String b(String str, int i16, int i17, int i18, com.tencent.mm.storage.y0 y0Var, String str2) {
        return c(str, i16, i17, i18, y0Var, str2, -1, -1, "", "", 0);
    }

    public static String c(String str, int i16, int i17, int i18, com.tencent.mm.storage.y0 y0Var, String str2, int i19, int i26, String str3, String str4, int i27) {
        String strReplace;
        String strSubstring;
        boolean z16;
        boolean z17;
        if (!((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(str)) {
            return str;
        }
        int i28 = com.tencent.mm.storage.i1.f183472b;
        if (i28 <= 0 && i17 < 0 && i16 < 0 && i18 <= 0) {
            return str;
        }
        int iIndexOf = str.indexOf("#");
        boolean z18 = false;
        if (iIndexOf > 0) {
            strReplace = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf);
        } else {
            strReplace = str;
            strSubstring = "";
        }
        boolean z19 = true;
        if (str.contains("?")) {
            z16 = false;
        } else {
            strReplace = strReplace + "?";
            z16 = true;
        }
        if (y0Var != null && y0Var.J0()) {
            z18 = true;
        }
        if (z18) {
            z19 = !strReplace.contains("&scene=");
            z17 = !strReplace.contains("&subscene=");
        } else {
            z17 = true;
        }
        if (i16 >= 0 && z19) {
            strReplace = strReplace.replaceAll("(&scene=[\\d]*)", "").replaceAll("(\\?scene=[\\d]*)", "?") + "&scene=" + i16;
        }
        if (i17 >= 0 && z17) {
            strReplace = strReplace.replaceAll("(&subscene=[\\d]*)", "").replaceAll("(\\?subscene=[\\d]*)", "?") + "&subscene=" + i17;
        }
        if (i28 > 0) {
            strReplace = strReplace + "&sessionid=" + i28;
        }
        if (i19 >= 0) {
            strReplace = strReplace + "&flutter_pos=" + i19;
        }
        if (i18 > 0) {
            strReplace = (strReplace + "&clicktime=" + i18) + "&enterid=" + i18;
        }
        if (!x8.K0(str2)) {
            strReplace = strReplace + "&search_click_id=" + str2;
        }
        if (i26 > 0) {
            strReplace = strReplace + "&finder_biz_enter_id=" + i26;
        }
        if (!x8.K0(str3)) {
            strReplace = strReplace + "&ranksessionid=" + str3;
        }
        if (!x8.K0(str4) && i27 > 0) {
            strReplace = (strReplace + "&jumppath=" + str4) + "&jumppathdepth=" + i27;
        }
        if (z16) {
            strReplace = strReplace.replace("?&", "?");
        }
        return strReplace + strSubstring;
    }

    public static String d(int i16) {
        if (i16 <= 0) {
            return null;
        }
        long j16 = i16;
        if (j16 >= 86400) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(j16 < 3600 ? "mm:ss" : "HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0:00"));
        return simpleDateFormat.format(Long.valueOf(j16 * 1000));
    }

    public static jl0 e(i8 i8Var, lm0 lm0Var) {
        q qVarU;
        f fVar;
        if (i8Var == null || !i8Var.n2() || i8Var.w2() || (qVarU = q.u(i8Var.X1())) == null || (fVar = (f) qVarU.x(f.class)) == null) {
            return null;
        }
        if (fVar.f347255b == -1 && fVar.f347266m != 1) {
            return null;
        }
        jl0 jl0Var = new jl0();
        jl0Var.f402504e = fVar.f347260g;
        jl0Var.f402503d = fVar.f347255b;
        jl0Var.f402517u = fVar.f347261h;
        jl0Var.f402509m = fVar.f347263j;
        jl0Var.f402505f = fVar.f347258e;
        jl0Var.f402506g = fVar.f347259f;
        jl0Var.f402508i = fVar.f347257d;
        jl0Var.f402507h = fVar.f347256c;
        jl0Var.f402514r = qVarU.f347499y;
        jl0Var.f402510n = qVarU.f347487v;
        jl0Var.f402511o = qVarU.f347491w;
        lm0Var.r(qVarU.f347423f);
        lm0Var.j(qVarU.f347427g);
        return jl0Var;
    }

    public static jl0 f(q0 q0Var, lm0 lm0Var, String str, String str2) {
        if (q0Var == null || q0Var.f347516o == -1) {
            return null;
        }
        jl0 jl0Var = new jl0();
        int i16 = q0Var.f347516o;
        jl0Var.f402504e = i16 == 5 ? 1 : 0;
        jl0Var.f402503d = i16;
        jl0Var.f402517u = q0Var.I;
        jl0Var.f402509m = q0Var.G;
        jl0Var.f402505f = q0Var.E;
        jl0Var.f402506g = q0Var.F;
        jl0Var.f402508i = q0Var.f347519q;
        jl0Var.f402507h = (int) q0Var.f347512h;
        jl0Var.f402510n = str;
        jl0Var.f402511o = str2;
        jl0Var.f402514r = q0Var.f347513i;
        lm0Var.r(q0Var.f347508d);
        lm0Var.j(q0Var.f347515n);
        return jl0Var;
    }

    public static jl0 g(i8 i8Var) {
        q qVarU;
        f fVar;
        if (i8Var == null || !i8Var.P2() || (qVarU = q.u(i8Var.X1())) == null || (fVar = (f) qVarU.x(f.class)) == null || fVar.f347265l == null) {
            return null;
        }
        jl0 jl0Var = new jl0();
        jl0Var.f402510n = qVarU.f347487v;
        jl0Var.f402511o = qVarU.f347491w;
        g1 g1Var = fVar.f347265l;
        jl0Var.f402515s = g1Var.f399814d;
        jl0Var.f402516t = g1Var.f399815e;
        jl0Var.f402509m = g1Var.f399816f;
        jl0Var.f402514r = g1Var.f399818h;
        jl0Var.f402505f = g1Var.f399820m;
        jl0Var.f402506g = g1Var.f399821n;
        jl0Var.f402508i = g1Var.f399819i;
        return jl0Var;
    }

    public static int h() {
        Context context = a3.f181960a;
        if (!w4.s(context)) {
            return 100;
        }
        if (w4.o(context)) {
            return 2;
        }
        if (w4.p(context)) {
            return 3;
        }
        if (w4.q(context)) {
            return 4;
        }
        if (w4.r(context)) {
            return 5;
        }
        return w4.i(context) == 0 ? 1 : 0;
    }

    public static String i(Context context, int i16, String str, String str2, long j16) {
        if (context == null) {
            m2.s("MicroMsg.AppMsgBizHelper", "getReaderAppMsgContent: context is null", null);
            return null;
        }
        if (str == null || str2 == null) {
            m2.s("MicroMsg.AppMsgBizHelper", "getReaderAppMsgContent: msg is null", null);
            return null;
        }
        rg0.j1.i();
        if (!rg0.j1.u().l()) {
            u7.k(context, null);
            return null;
        }
        try {
            k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(j16, str);
            LinkedList linkedList = k0VarGa.f347349i;
            if (linkedList != null && linkedList.size() > 0 && i16 < linkedList.size()) {
                q0 q0Var = (q0) linkedList.get(i16);
                q qVar = new q();
                qVar.f347423f = q0Var.f347508d;
                qVar.f347427g = q0Var.f347515n;
                qVar.f347431h = "view";
                qVar.f347435i = 5;
                qVar.f347439j = q0Var.f347509e;
                qVar.f347487v = k0VarGa.f347346f;
                qVar.f347491w = k0VarGa.f347347g;
                qVar.f347495x = k0VarGa.f347348h;
                qVar.f347499y = j(q0Var);
                f fVar = new f();
                int i17 = q0Var.f347516o;
                fVar.f347255b = i17;
                fVar.f347261h = q0Var.I;
                if (i17 == 5 || i17 == 16) {
                    fVar.f347263j = q0Var.G;
                    fVar.f347256c = (int) q0Var.f347512h;
                    fVar.f347257d = q0Var.f347519q;
                    fVar.f347258e = q0Var.E;
                    fVar.f347259f = q0Var.F;
                }
                qVar.f(fVar);
                if (x8.K0(qVar.f347499y)) {
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str2);
                    if (q0VarQ0 != null) {
                        qVar.f347499y = q0VarQ0.c();
                    }
                }
                return q.t(qVar, null, null);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppMsgBizHelper", e16, "", new Object[0]);
            m2.e("MicroMsg.AppMsgBizHelper", "retransmit app msg error : %s", e16.getLocalizedMessage());
        }
        return null;
    }

    public static String j(q0 q0Var) {
        int i16 = q0Var.f347516o;
        return (i16 == 5 || i16 == 16) ? x8.K0(q0Var.f347513i) ? q0Var.D : q0Var.f347513i : x8.K0(q0Var.D) ? q0Var.f347513i : q0Var.D;
    }

    public static boolean k(String str) {
        return vt0.m.a(str);
    }

    public static String l(String str) {
        Map mapW = q.w(str);
        if (mapW == null) {
            mapW = da.c(str, "msg", null);
        }
        if (mapW != null) {
            String str2 = (String) mapW.get(".msg.appmsg.mmreader.category.item.title");
            return str2 == null ? "" : str2;
        }
        p0 p0Var = new p0();
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = p0Var.f347349i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            q0 q0Var = (q0) it.next();
            if (!x8.K0(q0Var.f347508d)) {
                sb6.append(q0Var.f347508d);
                break;
            }
        }
        return sb6.toString();
    }
}
