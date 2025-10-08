package ls0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y2 extends vh5.l implements di5.p {
    public y2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y2(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y2 y2Var = new y2((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (g5.f299617d == x2.f300152e) {
            g5.d(g5.f299614a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "awaitInit - not in INITIALIZING state", null);
        }
        return oh5.f0.f319900a;
    }
}
