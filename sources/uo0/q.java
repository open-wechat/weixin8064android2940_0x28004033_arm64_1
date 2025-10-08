package uo0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f374607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f374608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f374609f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(double d16, pq0.a0 a0Var, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f374607d = d16;
        this.f374608e = a0Var;
        this.f374609f = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f374607d, this.f374608e, this.f374609f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f0 f0Var = this.f374609f;
        MJTime mJTimeFromSeconds = MJTime.fromSeconds(this.f374607d / this.f374608e.s(f0Var.e4().getTimelineLayoutType()));
        y8 y8VarG3 = f0Var.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        kotlin.jvm.internal.o.d(mJTimeFromSeconds);
        y8VarG3.h4(mJTimeFromSeconds, true, 0L);
        return oh5.f0.f319900a;
    }
}
