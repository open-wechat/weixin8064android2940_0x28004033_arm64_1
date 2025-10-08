package lk5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.c3;
import kk5.r0;
import kk5.s0;
import kk5.z0;
import ph5.n0;

/* loaded from: classes14.dex */
public abstract class e {
    public static final c3 a(List types) {
        z0 z0Var;
        kotlin.jvm.internal.o.g(types, "types");
        int size = types.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types".toString());
        }
        if (size == 1) {
            return (c3) n0.x0(types);
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(types, 10));
        Iterator it = types.iterator();
        boolean z16 = false;
        boolean z17 = false;
        while (it.hasNext()) {
            c3 c3Var = (c3) it.next();
            z16 = z16 || s0.a(c3Var);
            if (c3Var instanceof z0) {
                z0Var = (z0) c3Var;
            } else {
                if (!(c3Var instanceof kk5.e0)) {
                    throw new oh5.j();
                }
                kotlin.jvm.internal.o.g(c3Var, "<this>");
                z0Var = ((kk5.e0) c3Var).f291144e;
                z17 = true;
            }
            arrayList.add(z0Var);
        }
        if (z16) {
            return mk5.m.c(mk5.l.D, types.toString());
        }
        g0 g0Var = g0.f298617a;
        if (!z17) {
            return g0Var.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(types, 10));
        Iterator it5 = types.iterator();
        while (it5.hasNext()) {
            arrayList2.add(kk5.h0.d((c3) it5.next()));
        }
        return r0.a(g0Var.b(arrayList), g0Var.b(arrayList2));
    }
}
