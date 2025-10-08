package cp0;

import com.tencent.maas.model.time.MJTimeRange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes6.dex */
public final class b0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f204730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f204731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204732f;

    public b0(i1 i1Var, j jVar, pq0.a0 a0Var) {
        this.f204730d = i1Var;
        this.f204731e = jVar;
        this.f204732f = a0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        RandomAccess randomAccess;
        pq0.r rVar = (pq0.r) obj;
        i1 i1Var = this.f204730d;
        ((ArrayList) i1Var.G).clear();
        if (rVar != null) {
            List list = i1Var.G;
            pq0.a0 a0Var = this.f204732f;
            a0Var.getClass();
            if (rVar.l()) {
                MJTimeRange mJTimeRangeI = rVar.i();
                List list2 = a0Var.f329777g.f329861i;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    pq0.j0 j0Var = (pq0.j0) next;
                    if (j0Var.i().getEndTime().equalsTo(mJTimeRangeI.getStartTime()) || j0Var.h().equalsTo(mJTimeRangeI.getEndTime())) {
                        arrayList.add(next);
                    }
                }
                randomAccess = arrayList;
            } else {
                randomAccess = ph5.p0.f327427d;
            }
            ((ArrayList) list).addAll(randomAccess);
        }
        this.f204731e.G();
    }
}
