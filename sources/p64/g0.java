package p64;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;

/* loaded from: classes10.dex */
public abstract class g0 {
    public static final float a(e64.o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        e64.x xVarE = b64.c.e(o0Var);
        e64.g0 g0VarF = xVarE != null ? f(xVarE) : null;
        return (o0Var.f219275s != 0 || (g0VarF != null ? j(g0VarF) : false)) ? 1.0f : 0.3f;
    }

    public static final String b(e64.o1 o1Var) {
        LinkedList linkedList;
        String strC;
        kotlin.jvm.internal.o.g(o1Var, "<this>");
        e64.g0 g0VarG = g(o1Var);
        return (g0VarG == null || (linkedList = g0VarG.f219091f) == null || (strC = c(linkedList)) == null) ? "" : strC;
    }

    public static final String c(LinkedList linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        String strF = k2.f(a3.f181960a);
        Iterator it = linkedList.iterator();
        String text = "";
        while (it.hasNext()) {
            e64.f0 f0Var = (e64.f0) it.next();
            if (kotlin.jvm.internal.o.b(f0Var.f219080d, "en")) {
                text = f0Var.f219081e;
                kotlin.jvm.internal.o.f(text, "text");
            }
            if (kotlin.jvm.internal.o.b(f0Var.f219080d, strF)) {
                return f0Var.f219081e;
            }
        }
        return text;
    }

    public static final e64.o1 d(e64.p1 p1Var, String str) {
        kotlin.jvm.internal.o.g(p1Var, "<this>");
        Iterator it = p1Var.f219304g.iterator();
        while (it.hasNext()) {
            e64.o1 o1Var = (e64.o1) it.next();
            if (kotlin.jvm.internal.o.b(o1Var.f219278d, str) && g(o1Var) != null) {
                return o1Var;
            }
        }
        return null;
    }

    public static final e64.g0 e(e64.o1 o1Var, boolean z16) {
        kotlin.jvm.internal.o.g(o1Var, "<this>");
        if (z16 && o1Var.f219279e != 0) {
            return null;
        }
        Iterator it = o1Var.f219280f.iterator();
        while (it.hasNext()) {
            e64.g0 g0Var = (e64.g0) it.next();
            kotlin.jvm.internal.o.d(g0Var);
            int i16 = g0Var.f219093h;
            if (i16 < 0) {
                i16 = 0;
            }
            int i17 = g0Var.f219094i;
            if (i17 <= 0 || i17 <= i16) {
                i17 = Integer.MAX_VALUE;
            }
            if (k(g0Var, i16, i17)) {
                return g0Var;
            }
        }
        return null;
    }

    public static final e64.g0 f(e64.x xVar) {
        kotlin.jvm.internal.o.g(xVar, "<this>");
        LinkedList iconActions = xVar.f219373e;
        kotlin.jvm.internal.o.f(iconActions, "iconActions");
        return h(iconActions);
    }

    public static final e64.g0 g(e64.o1 o1Var) {
        kotlin.jvm.internal.o.g(o1Var, "<this>");
        LinkedList actions = o1Var.f219280f;
        kotlin.jvm.internal.o.f(actions, "actions");
        return h(actions);
    }

    public static final e64.g0 h(List list) {
        int i16;
        int i17;
        int i18;
        int i19;
        kotlin.jvm.internal.o.g(list, "<this>");
        Iterator it = list.iterator();
        e64.g0 g0Var = null;
        while (it.hasNext()) {
            e64.g0 g0Var2 = (e64.g0) it.next();
            kotlin.jvm.internal.o.g(g0Var2, "<this>");
            int i26 = g0Var2.f219093h;
            if (i26 < 0) {
                i26 = 0;
            }
            if (k(g0Var2, i26, Integer.MAX_VALUE) && (g0Var == null || (i16 = g0Var.f219093h) < (i17 = g0Var2.f219093h) || (i16 == i17 && ((i18 = g0Var.f219094i) == (i19 = g0Var2.f219094i) || i19 == 0 || (i18 != 0 && i18 < i19))))) {
                g0Var = g0Var2;
            }
        }
        return g0Var;
    }

    public static final boolean i(e64.p1 p1Var, String str) {
        kotlin.jvm.internal.o.g(p1Var, "<this>");
        Iterator it = p1Var.f219304g.iterator();
        while (it.hasNext()) {
            e64.o1 o1Var = (e64.o1) it.next();
            if (kotlin.jvm.internal.o.b(o1Var.f219278d, str) && g(o1Var) != null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean j(e64.g0 g0Var) {
        kotlin.jvm.internal.o.g(g0Var, "<this>");
        return (g0Var.f219090e & 1) != 0;
    }

    public static final boolean k(e64.g0 g0Var, int i16, int i17) {
        kotlin.jvm.internal.o.g(g0Var, "<this>");
        int iE = kc.e();
        if (i16 <= iE && iE <= i17) {
            String str = g0Var.f219089d;
            if (!(str == null || wk5.n0.K(str))) {
                return true;
            }
        }
        return false;
    }

    public static final String l(e64.p1 p1Var) {
        kotlin.jvm.internal.o.g(p1Var, "<this>");
        return "key:" + p1Var.f219301d + " cid:" + p1Var.f219302e + " }";
    }
}
