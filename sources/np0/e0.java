package np0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.narration.timeline.NarrationTimelineView;
import java.util.List;

/* loaded from: classes6.dex */
public final class e0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f313097d;

    public e0(j2 j2Var) {
        this.f313097d = j2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.v vVar;
        nq0.c cVar = (nq0.c) obj;
        j2 j2Var = this.f313097d;
        NarrationTimelineView narrationTimelineViewS4 = j2Var.s4();
        kotlin.jvm.internal.o.d(cVar);
        narrationTimelineViewS4.n(cVar);
        j2Var.G3().f4();
        pq0.a0 a0VarT4 = j2Var.t4();
        pq0.r rVarN = a0VarT4 != null ? a0VarT4.n() : null;
        pq0.f fVar = rVarN instanceof pq0.f ? (pq0.f) rVarN : null;
        if (fVar != null) {
            int iOrdinal = fVar.f329814j.ordinal();
            MJTime mJTimeA4 = iOrdinal != 1 ? iOrdinal != 2 ? j2Var.G3().a4() : fVar.i().getEndTime() : fVar.h();
            MJTime mJTime = (MJTime) j2Var.G3().D.getValue();
            if (mJTime == null) {
                mJTime = MJTime.InvalidTime;
            }
            if (mJTimeA4.isValid() && mJTime.isValid()) {
                j2Var.M3().Y3(mJTimeA4, mJTime);
            }
        }
        List<nq0.b> list = cVar.f313311a;
        if (!list.isEmpty()) {
            for (nq0.b bVar : list) {
                pq0.a0 a0VarT42 = j2Var.t4();
                pq0.r rVarK = a0VarT42 != null ? a0VarT42.K(bVar.f313308a) : null;
                if (rVarK != null) {
                    pq0.a0 a0VarT43 = j2Var.t4();
                    if ((a0VarT43 == null || (vVar = a0VarT43.f329777g) == null || !vVar.e(rVarK)) ? false : true) {
                        kotlinx.coroutines.l.d(j2Var.getLifecycleScope(), null, null, new d0(j2Var, rVarK, null), 3, null);
                    }
                }
            }
        }
    }
}
