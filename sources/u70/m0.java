package u70;

import java.util.LinkedHashMap;
import java.util.Map;
import wq4.i95;
import wq4.j95;
import wq4.l95;

/* loaded from: classes.dex */
public abstract class m0 {
    public static final boolean a(l95 l95Var, l95 l95Var2, di5.l lVar, di5.l lVar2) {
        String str = (String) lVar.invoke(l95Var2);
        String str2 = (String) lVar.invoke(l95Var);
        if (str2 == null || wk5.n0.K(str2)) {
            if (!(str == null || wk5.n0.K(str))) {
                return true;
            }
        } else {
            if (str == null || wk5.n0.K(str)) {
                long jLongValue = ((Number) lVar2.invoke(l95Var)).longValue();
                if (jLongValue > 0 && !l95Var2.getList(5).contains(Long.valueOf(jLongValue))) {
                    return true;
                }
            } else if (!kotlin.jvm.internal.o.b(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean b(l95 l95Var) {
        kotlin.jvm.internal.o.g(l95Var, "<this>");
        if (((i95) l95Var.getCustom(1)) == null) {
            return true;
        }
        String string = ((i95) l95Var.getCustom(1)).getString(1);
        return string == null || wk5.n0.K(string);
    }

    public static final boolean c(l95 l95Var) {
        kotlin.jvm.internal.o.g(l95Var, "<this>");
        if (((i95) l95Var.getCustom(0)) != null) {
            String string = ((i95) l95Var.getCustom(0)).getString(0);
            if (!(string == null || wk5.n0.K(string))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean d(l95 l95Var) {
        kotlin.jvm.internal.o.g(l95Var, "<this>");
        return c(l95Var) && b(l95Var) && ((l95Var.getLong(2) > 0L ? 1 : (l95Var.getLong(2) == 0L ? 0 : -1)) == 0);
    }

    public static final Map e(l95 l95Var) {
        kotlin.jvm.internal.o.g(l95Var, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zC = c(l95Var);
        f1 f1Var = k2.f370514w;
        if (!zC) {
            i95 i95Var = (i95) l95Var.getCustom(0);
            kotlin.jvm.internal.o.f(i95Var, "getRemarkData(...)");
            f1Var.a(linkedHashMap, 1, i95Var);
        }
        if (!b(l95Var)) {
            i95 i95Var2 = (i95) l95Var.getCustom(1);
            kotlin.jvm.internal.o.f(i95Var2, "getPhoneData(...)");
            f1Var.a(linkedHashMap, 2, i95Var2);
        }
        if (!(l95Var.getLong(2) == 0)) {
            i95 i95Var3 = new i95();
            i95Var3.set(4, Long.valueOf(l95Var.getLong(2)));
            i95Var3.set(5, (j95) l95Var.getCustom(6));
            f1Var.a(linkedHashMap, 3, i95Var3);
        }
        return linkedHashMap;
    }
}
