package ia0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class q0 extends vh5.l implements di5.p {
    public q0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q0 q0Var = new q0((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        q0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ya();
        return oh5.f0.f319900a;
    }
}
