package x74;

import android.content.Context;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import d30.c0;
import gf5.a20;
import gf5.e30;
import gf5.fz;
import gf5.jx;
import gf5.xx;
import java.util.Arrays;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import rn0.q;
import wq4.a96;
import wq4.b96;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a */
    public static final d f421293a = new d();

    /* renamed from: b */
    public static final mn0.i f421294b = new mn0.i(50);

    public static final b96 a(Context context, String title, jx jxVar, String imgPath) {
        xx xxVarE;
        LinkedList linkedList;
        o.g(context, "context");
        o.g(title, "title");
        o.g(imgPath, "imgPath");
        b96 b96Var = new b96();
        b96Var.f395379d = title;
        b96Var.f395380e = m(context, jxVar);
        int i16 = i(jxVar);
        b96Var.f395382g = i16;
        d dVar = f421293a;
        b96Var.f395381f = dVar.j(i16, jxVar);
        if (jxVar != null && (xxVarE = jxVar.e()) != null && (linkedList = xxVarE.f246232e) != null) {
            b96Var.f395386n.addAll(linkedList);
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        String strP3 = c2.ya().p3(null, imgPath, true);
        if (strP3 == null) {
            strP3 = "";
        }
        b96Var.f395385m = strP3;
        b96Var.f395383h = dVar.h(b96Var.f395382g, jxVar);
        String strF = dVar.f(jxVar);
        b96Var.f395384i = strF != null ? strF : "";
        return b96Var;
    }

    public static final b96 b(Context context, a aVar, q content, i8 i8Var) {
        jx jxVar;
        xx xxVarE;
        LinkedList linkedList;
        o.g(context, "context");
        o.g(content, "content");
        b96 b96Var = new b96();
        b96Var.f395379d = content.f347423f;
        b96Var.f395380e = m(context, aVar != null ? aVar.f421286e : null);
        int i16 = i(aVar != null ? aVar.f421286e : null);
        b96Var.f395382g = i16;
        d dVar = f421293a;
        b96Var.f395381f = dVar.j(i16, aVar != null ? aVar.f421286e : null);
        if (aVar != null && (jxVar = aVar.f421286e) != null && (xxVarE = jxVar.e()) != null && (linkedList = xxVarE.f246232e) != null) {
            b96Var.f395386n.addAll(linkedList);
        }
        if (i8Var != null) {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            String strP3 = c2.ya().p3(i8Var, i8Var.I0(), true);
            if (strP3 == null) {
                strP3 = "";
            }
            b96Var.f395385m = strP3;
        }
        b96Var.f395383h = dVar.h(b96Var.f395382g, aVar != null ? aVar.f421286e : null);
        String strF = dVar.f(aVar != null ? aVar.f421286e : null);
        b96Var.f395384i = strF != null ? strF : "";
        return b96Var;
    }

    public static final b96 c(Context context, jx jxVar, String str) {
        LinkedList linkedList;
        o.g(context, "context");
        if (jxVar == null) {
            return new b96();
        }
        b96 b96Var = new b96();
        b96Var.f395379d = jxVar.f();
        b96Var.f395380e = m(context, jxVar);
        int i16 = i(jxVar);
        b96Var.f395382g = i16;
        d dVar = f421293a;
        b96Var.f395383h = dVar.h(i16, jxVar);
        String strF = dVar.f(jxVar);
        if (strF == null) {
            strF = "";
        }
        b96Var.f395384i = strF;
        if (str == null || str.length() == 0) {
            str = dVar.j(b96Var.f395382g, jxVar);
        }
        b96Var.f395381f = str;
        xx xxVarE = jxVar.e();
        if (xxVarE != null && (linkedList = xxVarE.f246232e) != null) {
            b96Var.f395386n.addAll(linkedList);
        }
        return b96Var;
    }

    public static final b96 d(Context context, String chatRoomTitle, jx jxVar, fz fzVar) {
        o.g(context, "context");
        o.g(chatRoomTitle, "chatRoomTitle");
        b96 b96Var = new b96();
        b96Var.f395379d = chatRoomTitle;
        b96Var.f395380e = context.getString(R.string.mjc);
        if (jxVar != null) {
            e30 e30VarB = jxVar.b();
            b96Var.f395381f = e30VarB != null ? e30VarB.b() : null;
            e30 e30VarB2 = jxVar.b();
            b96Var.f395383h = e30VarB2 != null ? e30VarB2.getNickname() : null;
        }
        if (fzVar != null) {
            b96Var.f395386n.add(fzVar.f());
        }
        return b96Var;
    }

    public static final String e(jx jxVar) {
        if (jxVar == null) {
            return "";
        }
        try {
            jx jxVar2 = new jx();
            boolean[] zArr = jxVar2.f241457y1;
            jxVar2.parseFrom(jxVar.toByteArray());
            jxVar2.f241435p = false;
            zArr[10] = true;
            jxVar2.f241446u = false;
            zArr[15] = true;
            jxVar2.f241455y = new a20();
            zArr[19] = true;
            String strEncodeToString = Base64.encodeToString(jxVar2.toByteArray(), 2);
            o.f(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        } catch (Exception e16) {
            m2.n("MicroMsg.TingCategoryUtils", e16, "encodeTingCategoryItem exception", new Object[0]);
            return "";
        }
    }

    public static final String g(jx jxVar) {
        if (jxVar == null) {
            return null;
        }
        e30 e30VarB = jxVar.b();
        String nickname = e30VarB != null ? e30VarB.getNickname() : null;
        if (nickname == null) {
            nickname = "";
        }
        if (!(nickname.length() == 0)) {
            return nickname;
        }
        String str = jxVar.f241457y1[6] ? jxVar.f241430i : "";
        return str != null ? str : "";
    }

    public static final int i(jx jxVar) {
        if (jxVar == null) {
            return 0;
        }
        int i16 = jxVar.f241433n;
        if (i16 == 4) {
            return 1;
        }
        if (i16 == 10) {
            xx xxVarE = jxVar.e();
            if (xxVarE != null && xxVarE.f246231d == 1) {
                return 2;
            }
        }
        if (jxVar.f241433n != 21 || jxVar.e().f246232e.size() < 3) {
            return jxVar.f241433n == 26 ? 4 : 0;
        }
        return 3;
    }

    public static final String k(jx jxVar) {
        if (jxVar == null) {
            return null;
        }
        return f421293a.j(i(jxVar), jxVar);
    }

    public static final String l(jx jxVar) {
        if (jxVar == null) {
            return "";
        }
        String string = jxVar.c().toString();
        String strC = jxVar.g().c();
        o.f(strC, "getRecommendId(...)");
        if (strC.length() > 0) {
            string = string + "-r-" + jxVar.g().c();
        }
        String strB = jxVar.g().b();
        o.f(strB, "getFeedidlistUniqueId(...)");
        if (strB.length() > 0) {
            string = string + "-f-" + jxVar.g().b();
        }
        if (jxVar.S <= 0) {
            return string;
        }
        return string + "-lt-" + jxVar.S;
    }

    public static final String m(Context context, jx jxVar) {
        int i16 = jxVar != null ? jxVar.f241433n : 0;
        if (!f421293a.t(i16)) {
            String string = context.getString(R.string.jz7);
            o.f(string, "getString(...)");
            return string;
        }
        if (q(i16)) {
            String strG = g(jxVar);
            String str = strG != null ? strG : "";
            if (!(str.length() > 0)) {
                String string2 = context.getString(R.string.jyf);
                o.f(string2, "getString(...)");
                return string2;
            }
            String string3 = context.getString(R.string.jyg);
            o.f(string3, "getString(...)");
            String str2 = String.format(string3, Arrays.copyOf(new Object[]{str}, 1));
            o.f(str2, "format(...)");
            return str2;
        }
        if (i16 == 4) {
            String string4 = context.getString(R.string.jz4);
            o.f(string4, "getString(...)");
            return string4;
        }
        if (i16 == 6) {
            String string5 = context.getString(R.string.jyi);
            o.f(string5, "getString(...)");
            return string5;
        }
        if (i16 == 21) {
            String string6 = context.getString(R.string.jz8);
            o.f(string6, "getString(...)");
            return string6;
        }
        if (r(i16)) {
            String string7 = context.getString(R.string.jyy);
            o.f(string7, "getString(...)");
            return string7;
        }
        if (i16 != 26) {
            return "";
        }
        String string8 = context.getString(R.string.m2_);
        o.f(string8, "getString(...)");
        return string8;
    }

    public static final String n(Context context, a96 a96Var) {
        o.g(context, "context");
        return a96Var == null ? "" : m(context, u(a96Var.f394558e));
    }

    public static final String o(Context context, jx jxVar, boolean z16) {
        o.g(context, "context");
        int i16 = jxVar != null ? jxVar.f241433n : 0;
        String string = !f421293a.t(i16) ? context.getString(R.string.jz7) : q(i16) ? context.getString(R.string.jyf) : i16 == 4 ? context.getString(R.string.jz4) : i16 == 6 ? context.getString(R.string.jyi) : i16 == 21 ? context.getString(R.string.jz8) : r(i16) ? context.getString(R.string.jyy) : context.getString(R.string.jz7);
        o.d(string);
        if (!z16) {
            return string;
        }
        return "[" + string + ']';
    }

    public static final String p(Context context, a96 a96Var) {
        o.g(context, "context");
        return o(context, u(a96Var != null ? a96Var.f394558e : null), true);
    }

    public static final boolean q(int i16) {
        return i16 == 3;
    }

    public static final boolean r(int i16) {
        return i16 == 9 || i16 == 7 || i16 == 19 || i16 == 28;
    }

    public static final boolean s(int i16) {
        return i16 == 22 || i16 == 23 || i16 == 12;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final gf5.jx u(java.lang.String r5) {
        /*
            r0 = 0
            r1 = 1
            if (r5 == 0) goto Ld
            int r2 = r5.length()
            if (r2 != 0) goto Lb
            goto Ld
        Lb:
            r2 = r0
            goto Le
        Ld:
            r2 = r1
        Le:
            r3 = 0
            if (r2 == 0) goto L12
            return r3
        L12:
            int r2 = r5.hashCode()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            mn0.i r4 = x74.d.f421294b
            java.lang.Object r2 = r4.get(r2)
            gf5.jx r2 = (gf5.jx) r2
            if (r2 == 0) goto L2a
            boolean[] r5 = r2.f241457y1
            r0 = 6
            boolean r5 = r5[r0]
            return r2
        L2a:
            int r2 = r5.length()
            if (r2 != 0) goto L31
            goto L32
        L31:
            r1 = r0
        L32:
            if (r1 == 0) goto L35
            goto L51
        L35:
            r1 = 2
            byte[] r5 = android.util.Base64.decode(r5, r1)     // Catch: java.lang.Exception -> L46
            if (r5 == 0) goto L51
            gf5.jx r1 = new gf5.jx     // Catch: java.lang.Exception -> L46
            r1.<init>()     // Catch: java.lang.Exception -> L46
            gf5.jx r5 = r1.parseFrom(r5)     // Catch: java.lang.Exception -> L46
            goto L52
        L46:
            r5 = move-exception
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r1 = "MicroMsg.TingCategoryUtils"
            java.lang.String r2 = "parseTingCategoryItem exception"
            com.tencent.mm.sdk.platformtools.m2.n(r1, r5, r2, r0)
        L51:
            r5 = r3
        L52:
            if (r5 == 0) goto L60
            int r0 = r5.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.j(r0, r5)
            r3 = r5
        L60:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x74.d.u(java.lang.String):gf5.jx");
    }

    public static final fz v(String str) {
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode != null) {
                return new fz().parseFrom(bArrDecode);
            }
            return null;
        } catch (Exception e16) {
            m2.n("MicroMsg.TingCategoryUtils", e16, "parseTingCategoryItem exception", new Object[0]);
            return null;
        }
    }

    public final String f(jx jxVar) {
        if (jxVar != null && jxVar.f241433n == 8 && jxVar.K) {
            return jxVar.b().b();
        }
        return null;
    }

    public final String h(int i16, jx jxVar) {
        e30 e30VarB;
        if (i16 == 2) {
            if (jxVar != null && (e30VarB = jxVar.b()) != null) {
                strF = e30VarB.getNickname();
            }
            return strF == null ? "" : strF;
        }
        if (i16 == 3) {
            strF = jxVar != null ? jxVar.f() : null;
            return strF == null ? "" : strF;
        }
        strF = jxVar != null ? jxVar.f241457y1[6] ? jxVar.f241430i : "" : null;
        return strF == null ? "" : strF;
    }

    public final String j(int i16, jx jxVar) {
        LinkedList linkedList;
        e30 e30VarB;
        String str = "";
        if (i16 == 2) {
            String strB = (jxVar == null || (e30VarB = jxVar.b()) == null) ? null : e30VarB.b();
            return strB == null ? "" : strB;
        }
        if (jxVar == null) {
            return "";
        }
        String strD = jxVar.d();
        if (!(strD == null || strD.length() == 0) || ((linkedList = jxVar.e().f246232e) != null && (strD = (String) ph5.n0.X(linkedList)) != null)) {
            str = strD;
        }
        o.d(str);
        return str;
    }

    public final boolean t(int i16) {
        return q(i16) || i16 == 4 || i16 == 6 || i16 == 21 || i16 == 9 || i16 == 7 || i16 == 19 || i16 == 26 || i16 == 28;
    }
}
