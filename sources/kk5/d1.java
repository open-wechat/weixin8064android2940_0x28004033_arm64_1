package kk5;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes14.dex */
public abstract class d1 {
    public static final c3 a(c3 c3Var, boolean z16) {
        kotlin.jvm.internal.o.g(c3Var, "<this>");
        v vVarA = u.a(v.f291218g, c3Var, z16, false, 4, null);
        if (vVarA != null) {
            return vVarA;
        }
        z0 z0VarB = b(c3Var);
        return z0VarB != null ? z0VarB : c3Var.A0(false);
    }

    public static final z0 b(o0 o0Var) {
        n0 n0Var;
        c2 c2VarW0 = o0Var.w0();
        n0 n0Var2 = c2VarW0 instanceof n0 ? (n0) c2VarW0 : null;
        if (n0Var2 == null) {
            return null;
        }
        LinkedHashSet<o0> linkedHashSet = n0Var2.f291189b;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedHashSet, 10));
        boolean z16 = false;
        for (o0 o0VarA : linkedHashSet) {
            if (z2.f(o0VarA)) {
                o0VarA = a(o0VarA.z0(), false);
                z16 = true;
            }
            arrayList.add(o0VarA);
        }
        if (z16) {
            o0 o0VarA2 = n0Var2.f291188a;
            if (o0VarA2 == null) {
                o0VarA2 = null;
            } else if (z2.f(o0VarA2)) {
                o0VarA2 = a(o0VarA2.z0(), false);
            }
            arrayList.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList);
            linkedHashSet2.hashCode();
            n0Var = new n0(linkedHashSet2, o0VarA2);
        } else {
            n0Var = null;
        }
        if (n0Var == null) {
            return null;
        }
        return n0Var.b();
    }

    public static final z0 c(z0 z0Var, z0 abbreviatedType) {
        kotlin.jvm.internal.o.g(z0Var, "<this>");
        kotlin.jvm.internal.o.g(abbreviatedType, "abbreviatedType");
        return s0.a(z0Var) ? z0Var : new a(z0Var, abbreviatedType);
    }
}
