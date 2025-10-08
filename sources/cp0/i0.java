package cp0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f204842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f204843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f204844f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(double d16, pq0.a0 a0Var, i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f204842d = d16;
        this.f204843e = a0Var;
        this.f204844f = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f204842d, this.f204843e, this.f204844f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i1 i1Var = this.f204844f;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f204842d / this.f204843e.s(i1Var.j4().getTimelineLayoutType()));
        y8 y8VarG3 = i1Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        return oh5.f0.f319900a;
    }
}
