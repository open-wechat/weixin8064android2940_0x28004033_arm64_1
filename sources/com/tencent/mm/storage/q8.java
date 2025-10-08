package com.tencent.mm.storage;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class q8 extends vh5.l implements di5.p {
    public q8(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q8(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new q8((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(com.tencent.mm.pluginsdk.model.c.f178957a.d());
    }
}
