package cp0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;

/* loaded from: classes6.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f205088d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.r f205089e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f205090f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205091g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(f7 f7Var, pq0.r rVar, i1 i1Var, pq0.a0 a0Var) {
        super(0);
        this.f205088d = f7Var;
        this.f205089e = rVar;
        this.f205090f = i1Var;
        this.f205091g = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f7 f7Var = this.f205088d;
        f7Var.J();
        pq0.r rVar = this.f205089e;
        pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
        if (cVar != null) {
            boolean z16 = !cVar.A();
            ClipSegment clipSegment = cVar.f329799p;
            clipSegment.getClass();
            Timeline timelineD = clipSegment.D();
            if (timelineD != null) {
                ClipSegment.I0(clipSegment, z16, timelineD);
            }
            f7Var.setIsMuted(z16);
            pq0.a0 a0Var = this.f205091g;
            i1 i1Var = this.f205090f;
            v3.a(a0Var, i1Var);
            i1Var.G3().S3();
        }
        return oh5.f0.f319900a;
    }
}
