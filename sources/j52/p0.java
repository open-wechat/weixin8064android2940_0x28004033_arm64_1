package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Continuation continuation, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        super(2, continuation);
        this.f277157d = h0Var;
        this.f277158e = h0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(continuation, this.f277157d, this.f277158e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ah0.v.V(new t0(this.f277158e));
        kotlinx.coroutines.o2.a((kotlinx.coroutines.q2) this.f277157d.f292782d, null, 1, null);
        return oh5.f0.f319900a;
    }
}
