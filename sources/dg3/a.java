package dg3;

import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import ph5.n0;
import wq4.il;
import wq4.lr3;

/* loaded from: classes4.dex */
public final class a implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ qb3.d f211150d;

    /* renamed from: e */
    public final /* synthetic */ c f211151e;

    /* renamed from: f */
    public final /* synthetic */ h2 f211152f;

    public a(qb3.d dVar, c cVar, h2 h2Var) {
        this.f211150d = dVar;
        this.f211151e = cVar;
        this.f211152f = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        il ilVar;
        zt0.a aVar = (zt0.a) obj;
        au0.f fVar = aVar.f9202a;
        au0.f fVar2 = au0.f.f9194e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (fVar != fVar2) {
            return f0Var;
        }
        lr3 lr3Var = (aVar.f9204c == 0 && aVar.f9203b == 0) ? (lr3) aVar.f9207f : null;
        int i16 = 0;
        qb3.d dVar = this.f211150d;
        if (lr3Var == null) {
            dVar.f335203b = false;
        } else {
            ArrayList arrayList = new ArrayList();
            LinkedList<il> linkedList = lr3Var.f404338d;
            if (linkedList != null) {
                for (il ilVar2 : linkedList) {
                    kotlin.jvm.internal.o.d(ilVar2);
                    arrayList.add(new d(ilVar2, 0, 2, null));
                }
            }
            dVar.f335204c.addAll(arrayList);
            dVar.f335203b = lr3Var.f404339e == 1;
            d dVar2 = (d) n0.i0(arrayList);
            if (dVar2 != null && (ilVar = dVar2.f211162d) != null) {
                i16 = ilVar.f401686e;
            }
            this.f211151e.f211160e = i16;
        }
        if (!dVar.f335203b) {
            dVar.f335204c.add(new d(null, 1, 1, null));
        }
        Object objEmit = this.f211152f.emit(dVar, continuation);
        return objEmit == uh5.a.f373049d ? objEmit : f0Var;
    }
}
