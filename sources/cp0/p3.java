package cp0;

import android.graphics.Rect;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class p3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(i1 i1Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f204976e = i1Var;
        this.f204977f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p3(this.f204976e, this.f204977f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204975d;
        i1 i1Var = this.f204976e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f204975d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        pq0.r rVarN = this.f204977f.n();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (rVarN == null) {
            return f0Var;
        }
        ClipTimelineView clipTimelineViewJ4 = i1Var.j4();
        MJID segmentID = rVarN.f329848b;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        mq0.h hVar = clipTimelineViewJ4.timelineLayoutCalc;
        Rect rectB = hVar != null ? hVar.b(segmentID, false) : null;
        if (rectB == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return f0Var;
        }
        double scrolledX = i1Var.j4().getScrolledX() + i1Var.j4().getInsets().f419668a;
        double d16 = rectB.right;
        Segment segment = rVarN.f329847a;
        MJTime mJTimeA = d16 >= scrolledX ? segment.A() : segment.B().getEndTime().sub(new MJTime(1L));
        ClipTimelineView clipTimelineViewJ42 = i1Var.j4();
        kotlin.jvm.internal.o.d(mJTimeA);
        BaseTimelineView.l(clipTimelineViewJ42, mJTimeA, false, 2, null);
        y8 y8VarG32 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
        y8VarG32.h4(mJTimeA, true, 0L);
        return f0Var;
    }
}
