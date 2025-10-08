package cp0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f205011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205012e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205013f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(i1 i1Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f205012e = i1Var;
        this.f205013f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f205012e, this.f205013f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f205011d;
        i1 i1Var = this.f205012e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MJTime ZeroTime = MJTime.ZeroTime;
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            i1Var.n4(ZeroTime);
            pq0.a0 a0Var = this.f205013f;
            pq0.i0.m(a0Var);
            a0Var.g();
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            this.f205011d = 1;
            if (y8.T3(y8VarG3, null, ZeroTime, false, this, 5, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        i1Var.j4().a();
        ClipTimelineView clipTimelineViewJ4 = i1Var.j4();
        MJTime ZeroTime2 = MJTime.ZeroTime;
        kotlin.jvm.internal.o.f(ZeroTime2, "ZeroTime");
        BaseTimelineView.l(clipTimelineViewJ4, ZeroTime2, false, 2, null);
        i1Var.o4();
        return oh5.f0.f319900a;
    }
}
