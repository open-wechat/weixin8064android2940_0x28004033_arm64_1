package uo0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f374618d;

    /* renamed from: e, reason: collision with root package name */
    public int f374619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f374620f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.f f374621g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f374622h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(pq0.a0 a0Var, pq0.f fVar, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f374620f = a0Var;
        this.f374621g = fVar;
        this.f374622h = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f374620f, this.f374621g, this.f374622h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJTimeRange mJTimeRange;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f374619e;
        f0 f0Var = this.f374622h;
        pq0.f fVar = this.f374621g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pq0.a0 a0Var = this.f374620f;
            a0Var.I(fVar);
            MJTimeRange mJTimeRangeI = fVar.i();
            MJTime mJTimeC = a0Var.f329777g.c();
            fVar.f329819o = true;
            f0Var.e4().o();
            MJTime endTime = mJTimeRangeI.getEndTime();
            kotlin.jvm.internal.o.f(endTime, "getEndTime(...)");
            fVar.w(endTime);
            fVar.v(mJTimeC);
            y8 y8VarG3 = f0Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f374618d = mJTimeRangeI;
            this.f374619e = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
            mJTimeRange = mJTimeRangeI;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mJTimeRange = (MJTimeRange) this.f374618d;
            ResultKt.throwOnFailure(obj);
        }
        MJTime endTime2 = mJTimeRange.getEndTime();
        kotlin.jvm.internal.o.f(endTime2, "getEndTime(...)");
        fVar.v(endTime2);
        MJTime duration = mJTimeRange.getDuration();
        kotlin.jvm.internal.o.f(duration, "getDuration(...)");
        fVar.w(duration);
        fVar.f329819o = false;
        f0Var.e4().p();
        BaseTimelineView.i(f0Var.e4(), false, 1, null);
        return oh5.f0.f319900a;
    }
}
