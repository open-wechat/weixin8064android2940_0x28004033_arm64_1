package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k2 extends vh5.l implements di5.p {
    public k2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k2 k2Var = new k2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        o6 o6Var = t2.f371185i;
        if (o6Var != null) {
            o6Var.c(j2.f371017d);
        }
        return oh5.f0.f319900a;
    }
}
