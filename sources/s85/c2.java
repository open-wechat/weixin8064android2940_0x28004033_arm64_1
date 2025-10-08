package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class c2 extends vh5.l implements di5.p {
    public c2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c2 c2Var = new c2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a aVar2 = i2.f353906c;
        if (aVar2 != null) {
            aVar2.x();
        }
        return oh5.f0.f319900a;
    }
}
