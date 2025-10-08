package kk5;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes14.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k2 f291172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(k2 k2Var) {
        super(1);
        this.f291172d = k2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.e2 e2Var;
        l2 l2VarA;
        h2 h2Var = (h2) obj;
        ti5.e2 e2Var2 = h2Var.f291161a;
        k2 k2Var = this.f291172d;
        k2Var.getClass();
        c0 c0Var = h2Var.f291162b;
        hj5.a aVar = (hj5.a) c0Var;
        Set set = aVar.f262275e;
        if (set != null && set.contains(e2Var2.a())) {
            return k2Var.a(c0Var);
        }
        z0 z0VarK = e2Var2.k();
        kotlin.jvm.internal.o.f(z0VarK, "getDefaultType(...)");
        LinkedHashSet<ti5.e2> linkedHashSet = new LinkedHashSet();
        ok5.c.d(z0VarK, z0VarK, linkedHashSet, set);
        int iC = ph5.b1.c(ph5.d0.q(linkedHashSet, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (ti5.e2 e2Var3 : linkedHashSet) {
            if (set == null || !set.contains(e2Var3)) {
                Set set2 = aVar.f262275e;
                e2Var = e2Var3;
                l2VarA = k2Var.f291175a.a(e2Var, c0Var, k2Var, k2Var.b(e2Var, hj5.a.a(aVar, null, null, false, false, set2 != null ? ph5.q1.h(set2, e2Var2) : ph5.o1.a(e2Var2), null, 47, null)));
            } else {
                l2VarA = z2.m(e2Var3, c0Var);
                e2Var = e2Var3;
            }
            linkedHashMap.put(e2Var.g(), l2VarA);
        }
        v2 v2VarE = v2.e(e2.c(f2.f291152b, linkedHashMap, false, 2, null));
        List upperBounds = e2Var2.getUpperBounds();
        kotlin.jvm.internal.o.f(upperBounds, "getUpperBounds(...)");
        qh5.q qVar = (qh5.q) k2Var.c(v2VarE, upperBounds, c0Var);
        if (!(!qVar.isEmpty())) {
            return k2Var.a(c0Var);
        }
        k2Var.f291176b.getClass();
        if (qVar.d() == 1) {
            return (o0) ph5.n0.w0(qVar);
        }
        throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds".toString());
    }
}
