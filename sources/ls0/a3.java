package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a3 extends vh5.l implements di5.p {
    public a3(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a3(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a3 a3Var = new a3((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (g5.f299617d == x2.f300154g) {
            g5.d(g5.f299614a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "awaitRelease - not in RELEASING state", null);
        }
        return oh5.f0.f319900a;
    }
}
