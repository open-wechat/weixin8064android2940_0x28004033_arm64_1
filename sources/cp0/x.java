package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class x implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205097e;

    public x(i1 i1Var, pq0.a0 a0Var) {
        this.f205096d = i1Var;
        this.f205097e = a0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        nq0.c cVar = (nq0.c) obj;
        i1 i1Var = this.f205096d;
        ClipTimelineView clipTimelineViewJ4 = i1Var.j4();
        kotlin.jvm.internal.o.d(cVar);
        clipTimelineViewJ4.n(cVar);
        i1Var.o4();
        List list = cVar.f313311a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MJID mjid = ((nq0.b) it.next()).f313308a;
                pq0.a0 a0Var = this.f205097e;
                pq0.r rVarK = a0Var.K(mjid);
                if (rVarK != null && a0Var.f329777g.e(rVarK)) {
                    kotlinx.coroutines.l.d(i1Var.getLifecycleScope(), null, null, new w(a0Var, rVarK, null), 3, null);
                }
            }
        }
    }
}
