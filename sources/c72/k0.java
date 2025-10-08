package c72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k0 extends vh5.l implements di5.p {
    public k0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = new k0((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bv4.m mVarC = bv4.n0.c(zj0.q0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zj0.q0.V6((zj0.q0) mVarC, false, 1, null);
        return oh5.f0.f319900a;
    }
}
