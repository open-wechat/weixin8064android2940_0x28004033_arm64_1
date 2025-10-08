package np0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f313170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313171e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j2 f313172f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(double d16, pq0.a0 a0Var, j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f313170d = d16;
        this.f313171e = a0Var;
        this.f313172f = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f313170d, this.f313171e, this.f313172f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 o0Var = (o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j2 j2Var = this.f313172f;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f313170d / this.f313171e.s(j2Var.s4().getTimelineLayoutType()));
        y8 y8VarG3 = j2Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        return oh5.f0.f319900a;
    }
}
