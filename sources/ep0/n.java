package ep0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.crop.CropMaterialTimelineView;
import cp0.i1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f222606d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f222607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f222608f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f222609g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CropMaterialTimelineView f222610h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f222611i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f222612m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(g0 g0Var, double d16, pq0.a0 a0Var, CropMaterialTimelineView cropMaterialTimelineView, o oVar, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f222607e = g0Var;
        this.f222608f = d16;
        this.f222609g = a0Var;
        this.f222610h = cropMaterialTimelineView;
        this.f222611i = oVar;
        this.f222612m = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f222607e, this.f222608f, this.f222609g, this.f222610h, this.f222611i, this.f222612m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f222606d;
        g0 g0Var = this.f222607e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = g0Var.G3();
            this.f222606d = 1;
            if (y8VarG3.j4(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f222608f / this.f222609g.s(this.f222610h.getTimelineLayoutType()));
        kotlin.jvm.internal.o.f(mJTimeFromSeconds, "fromSeconds(...)");
        o oVar = this.f222611i;
        MJTime mJTime = oVar.f222613a;
        kotlin.jvm.internal.o.f(mJTime, "access$getMinTargetTime$p(...)");
        MJTime mJTimeA = ao0.v.a(mJTimeFromSeconds, mJTime);
        MJTime mJTime2 = oVar.f222614b;
        kotlin.jvm.internal.o.f(mJTime2, "access$getMaxTargetTime$p(...)");
        MJTime mJTimeB = ao0.v.b(mJTimeA, mJTime2);
        ClipSegment clipSegment = this.f222612m;
        MJTime mJTimeAdd = clipSegment.A().add(mJTimeB);
        kotlin.jvm.internal.o.d(mJTimeAdd);
        MJTime mJTime3 = oVar.f222615c;
        kotlin.jvm.internal.o.f(mJTime3, "access$getMaxPlaybackTimeInTimeline$p(...)");
        g0Var.H = ao0.v.b(mJTimeAdd, mJTime3);
        ((i1) ((oh5.n) g0Var.C).getValue()).n4(g0Var.H);
        Double d16 = new Double(clipSegment.v1());
        double dDoubleValue = d16.doubleValue();
        if (!((Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? false : true)) {
            d16 = null;
        }
        MJTime mJTimeAdd2 = mJTimeB.add(clipSegment.x1().getStartTime().multi(1 / (d16 != null ? d16.doubleValue() : 1.0d)));
        kotlin.jvm.internal.o.f(mJTimeAdd2, "add(...)");
        if (g0Var.G3().R) {
            g0Var.G3().R3(mJTimeAdd2, false);
        }
        d dVar = (d) g0Var.f65158w;
        if (dVar != null) {
            dVar.K(mJTimeB);
        }
        return oh5.f0.f319900a;
    }
}
