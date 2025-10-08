package xj5;

import java.util.ArrayList;
import java.util.Iterator;
import jk5.c0;
import jk5.u;
import kk5.d3;
import kk5.i0;
import kk5.l2;
import kk5.n2;
import kk5.q2;
import kk5.r1;
import kk5.u0;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.d0;
import ti5.e2;

/* loaded from: classes14.dex */
public abstract class f {
    public static final l2 a(l2 l2Var, e2 e2Var) {
        if (e2Var == null || l2Var.b() == d3.f291134f) {
            return l2Var;
        }
        if (e2Var.r() != l2Var.b()) {
            c cVar = new c(l2Var);
            r1.f291205e.getClass();
            return new n2(new a(l2Var, cVar, false, r1.f291206f));
        }
        if (!l2Var.a()) {
            return new n2(l2Var.getType());
        }
        c0 NO_LOCKS = u.f280825e;
        o.f(NO_LOCKS, "NO_LOCKS");
        return new n2(new u0(NO_LOCKS, new d(l2Var)));
    }

    public static q2 b(q2 q2Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        o.g(q2Var, "<this>");
        if (!(q2Var instanceof i0)) {
            return new e(q2Var, z16);
        }
        i0 i0Var = (i0) q2Var;
        l2[] l2VarArr = i0Var.f291165c;
        o.g(l2VarArr, "<this>");
        e2[] other = i0Var.f291164b;
        o.g(other, "other");
        int iMin = Math.min(l2VarArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i17 = 0; i17 < iMin; i17++) {
            arrayList.add(new l(l2VarArr[i17], other[i17]));
        }
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            arrayList2.add(a((l2) lVar.f319907d, (e2) lVar.f319908e));
        }
        return new i0(other, (l2[]) arrayList2.toArray(new l2[0]), z16);
    }
}
