package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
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
        bd0.r1 r1Var = t2.f371187n;
        if (r1Var != null) {
            r1Var.a();
        }
        return oh5.f0.f319900a;
    }
}
