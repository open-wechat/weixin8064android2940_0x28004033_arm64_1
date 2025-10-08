package fl3;

import gl.e7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class i extends qb3.a {
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(d.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(d.class);
        }
        k kVar = (k) ((d) c1VarA).C3(k.class);
        int i16 = request.f335199b;
        int i17 = request.f335200c;
        lt4.d0 d0VarI = e7.f249165p.i();
        d0VarI.f300464c = "MicroMsg.DemoStorage";
        d0VarI.c(i17, i16);
        List listK = d0VarI.a().k(kVar.f182664g.L2(), o.class);
        if (!(!listK.isEmpty())) {
            listK = null;
        }
        if (listK != null) {
            ArrayList arrayList = dVar.f335204c;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listK, 10));
            Iterator it = listK.iterator();
            while (it.hasNext()) {
                arrayList2.add(new j((o) it.next()));
            }
            dVar.f335203b = arrayList2.size() > request.f335200c;
            arrayList.addAll(arrayList2);
        }
        kotlinx.coroutines.flow.h2 h2VarB = kotlinx.coroutines.flow.q2.b(0, 0, null, 7, null);
        us4.i.d(scope, null, new pb3.q0(h2VarB, dVar, null), 1, null);
        return h2VarB;
    }
}
