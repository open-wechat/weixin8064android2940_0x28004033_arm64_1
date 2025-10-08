package cp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;

/* loaded from: classes6.dex */
public final class q implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204982e;

    public q(pq0.a0 a0Var, i1 i1Var) {
        this.f204981d = a0Var;
        this.f204982e = i1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        pq0.a0 a0Var = this.f204981d;
        lq0.e eVarR = a0Var.r();
        lq0.e eVar = lq0.e.f299257f;
        i1 i1Var = this.f204982e;
        if (eVarR == eVar || a0Var.r() == lq0.e.f299258g) {
            ClipTimelineView clipTimelineViewJ4 = i1Var.j4();
            rr0.q mainItemDecoration = clipTimelineViewJ4.getMainItemDecoration();
            if (mainItemDecoration != null) {
                mainItemDecoration.p(clipTimelineViewJ4.H);
                return;
            }
            return;
        }
        ClipTimelineView clipTimelineViewJ42 = i1Var.j4();
        rr0.q mainItemDecoration2 = clipTimelineViewJ42.getMainItemDecoration();
        if (mainItemDecoration2 != null) {
            mainItemDecoration2.p(clipTimelineViewJ42.G);
        }
    }
}
