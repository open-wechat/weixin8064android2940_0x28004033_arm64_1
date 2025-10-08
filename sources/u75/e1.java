package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e1 extends vh5.l implements di5.p {
    public e1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e1 e1Var = new e1((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.plugin.voip.model.t1.f166754a.d();
        return oh5.f0.f319900a;
    }
}
