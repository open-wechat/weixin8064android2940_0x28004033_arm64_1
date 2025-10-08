package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gc0 extends vh5.l implements di5.p {
    public gc0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gc0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        gc0 gc0Var = new gc0((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gc0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "#requestFinderLiveEndNav net finally", null);
        return oh5.f0.f319900a;
    }
}
