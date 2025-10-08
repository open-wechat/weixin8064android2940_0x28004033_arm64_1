package com.tencent.mm.plugin.finder.feed.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qj extends vh5.l implements di5.p {
    public qj(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qj(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new qj((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
    }
}
