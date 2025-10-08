package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class q3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f204993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204995f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(i1 i1Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f204994e = i1Var;
        this.f204995f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q3(this.f204994e, this.f204995f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f204993d;
        i1 i1Var = this.f204994e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            MJTime ZeroTime = MJTime.ZeroTime;
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            this.f204993d = 1;
            if (y8.T3(y8VarG3, null, ZeroTime, false, this, 5, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MJTime ZeroTime2 = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime2, "ZeroTime");
        i1Var.n4(ZeroTime2);
        this.f204995f.g();
        i1Var.j4().a();
        ClipTimelineView clipTimelineViewJ4 = i1Var.j4();
        kotlin.jvm.internal.o.f(ZeroTime2, "ZeroTime");
        BaseTimelineView.l(clipTimelineViewJ4, ZeroTime2, false, 2, null);
        i1Var.o4();
        return oh5.f0.f319900a;
    }
}
