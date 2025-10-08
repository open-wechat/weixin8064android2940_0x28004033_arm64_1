package com.tencent.mm.plugin.finder.convert;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class lp extends vh5.l implements di5.p {
    public lp(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lp(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lp lpVar = new lp((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lpVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderNewStyle2BigCardConvert", "delete see later fail", null);
        return oh5.f0.f319900a;
    }
}
