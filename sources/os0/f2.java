package os0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f2 extends vh5.l implements di5.p {
    public f2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f2 f2Var = new f2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return oh5.f0.f319900a;
    }
}
