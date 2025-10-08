package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n3 extends vh5.l implements di5.q {
    public n3(Continuation continuation) {
        super(3, continuation);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        long j16 = ((z1.e) obj2).f441011a;
        n3 n3Var = new n3((Continuation) obj3);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return oh5.f0.f319900a;
    }
}
