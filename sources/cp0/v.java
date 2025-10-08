package cp0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;

/* loaded from: classes6.dex */
public final class v implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205067d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f205068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205069f;

    public v(i1 i1Var, j jVar, pq0.a0 a0Var) {
        this.f205067d = i1Var;
        this.f205068e = jVar;
        this.f205069f = a0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Timeline timeline;
        AspectRatio aspectRatioK;
        MJID mjid;
        nq0.f fVar = (nq0.f) obj;
        if (fVar == null) {
            return;
        }
        i1 i1Var = this.f205067d;
        int width = i1Var.j4().getWidth();
        j jVar = this.f205068e;
        pq0.a0 a0Var = this.f205069f;
        if (width > 0) {
            i1Var.G3().f4();
            i1Var.j4().a();
            BaseTimelineView.l(i1Var.j4(), fVar.f313331c, false, 2, null);
            i1Var.p4();
            jVar.J(a0Var.y());
            jVar.F();
        }
        MusicSegment musicSegmentM = a0Var.f329772b.f29855a.m();
        if (musicSegmentM != null) {
            musicSegmentM.N1();
        }
        MusicSegment musicSegmentM2 = a0Var.f329772b.f29855a.m();
        if (musicSegmentM2 != null && (mjid = musicSegmentM2.f29972a) != null) {
            i1Var.F3().S3(mjid);
        }
        pq0.a0 a0VarK4 = i1Var.k4();
        if (a0VarK4 == null || (timeline = a0VarK4.f329772b) == null || (aspectRatioK = timeline.k()) == null) {
            return;
        }
        com.tencent.maas.moviecomposing.c cVar = aspectRatioK.f29811a;
        kotlin.jvm.internal.o.f(cVar, "getAspectRatioType(...)");
        jq0.p pVar = (jq0.p) i1Var.i4().o4().a(jq0.q.f282086h);
        pVar.f282081c = jq0.o.f282078e;
        ((jq0.l) pVar.f282088a).a();
        jq0.n nVarO4 = i1Var.i4().o4();
        u uVar = new u(i1Var, aspectRatioK, jVar, cVar);
        nVarO4.getClass();
        nVarO4.f282072a.post(new jq0.m(uVar));
    }
}
