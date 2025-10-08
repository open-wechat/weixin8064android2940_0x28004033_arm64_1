package wd2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class g5 extends vh5.l implements di5.p {
    public g5(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g5(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g5 g5Var = new g5((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "#requestFinderLiveEndNav net finally", null);
        return oh5.f0.f319900a;
    }
}
