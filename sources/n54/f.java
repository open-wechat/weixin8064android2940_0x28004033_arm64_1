package n54;

import e64.j0;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes9.dex */
public abstract class f {
    public static final boolean a(j0 j0Var, j0 j0Var2) {
        o.g(j0Var, "<this>");
        if (j0Var2 == null || !o.b(j0Var.f219189d, j0Var2.f219189d)) {
            return false;
        }
        String str = j0Var.f219192g;
        if (str == null) {
            str = "";
        }
        String str2 = j0Var2.f219192g;
        return o.b(str, str2 != null ? str2 : "");
    }

    public static final boolean b(List list, List list2) {
        o.g(list, "<this>");
        if (list2 == null || list.size() != list2.size()) {
            return false;
        }
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if (!a((j0) obj, (j0) list2.get(i16))) {
                return false;
            }
            i16 = i17;
        }
        return true;
    }
}
