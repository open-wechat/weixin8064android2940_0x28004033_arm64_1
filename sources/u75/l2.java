package u75;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l2 extends vh5.l implements di5.p {
    public l2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l2 l2Var = new l2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l2Var.invokeSuspend(f0Var);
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
