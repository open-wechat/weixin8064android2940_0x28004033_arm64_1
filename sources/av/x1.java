package av;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x1 extends vh5.l implements di5.p {
    public x1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 x1Var = new x1((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x1Var.invokeSuspend(f0Var);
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
