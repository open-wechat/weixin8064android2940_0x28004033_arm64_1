package ik5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f270763d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(x xVar) {
        super(0);
        this.f270763d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f270763d;
        List list = xVar.f270767h.f312228v;
        kotlin.jvm.internal.o.f(list, "getConstructorList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Boolean boolC = pj5.f.f327817n.c(((nj5.r) obj).f312279g);
            kotlin.jvm.internal.o.f(boolC, "get(...)");
            if (boolC.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            gk5.t tVar = xVar.f270774r;
            if (!zHasNext) {
                return ph5.n0.r0(ph5.n0.r0(arrayList2, ph5.c0.j(xVar.t())), tVar.f248040a.f248021n.e(xVar));
            }
            nj5.r rVar = (nj5.r) it.next();
            gk5.s0 s0Var = tVar.f248048i;
            kotlin.jvm.internal.o.d(rVar);
            arrayList2.add(s0Var.d(rVar, false));
        }
    }
}
