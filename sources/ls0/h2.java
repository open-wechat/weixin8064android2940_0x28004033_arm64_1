package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h2 extends vh5.l implements di5.p {
    public h2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h2 h2Var = new h2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l2 l2Var = l2.f299782a;
        ((Boolean) ((oh5.n) l2.f299785d).getValue()).booleanValue();
        return oh5.f0.f319900a;
    }
}
