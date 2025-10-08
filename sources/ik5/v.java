package ik5;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import ti5.d1;
import ti5.t0;

/* loaded from: classes14.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270765d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(x xVar) {
        super(0);
        this.f270765d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f270765d;
        xVar.getClass();
        t0 t0Var = t0.f364910f;
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (xVar.f270771o != t0Var) {
            return p0Var;
        }
        List<Integer> list = xVar.f270767h.A;
        kotlin.jvm.internal.o.d(list);
        if (!(!list.isEmpty())) {
            if (xVar.f() != t0Var) {
                return p0Var;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ti5.m mVarE = xVar.e();
            if (mVarE instanceof d1) {
                wj5.b.a(xVar, linkedHashSet, ((d1) mVarE).U(), false);
            }
            dk5.s sVarA = xVar.A();
            kotlin.jvm.internal.o.f(sVarA, "getUnsubstitutedInnerClassesScope(...)");
            wj5.b.a(xVar, linkedHashSet, sVarA, true);
            return ph5.n0.D0(linkedHashSet, new wj5.a());
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            gk5.t tVar = xVar.f270774r;
            gk5.q qVar = tVar.f248040a;
            kotlin.jvm.internal.o.d(num);
            ti5.g gVarB = qVar.b(gk5.t0.a(tVar.f248041b, num.intValue()));
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        return arrayList;
    }
}
