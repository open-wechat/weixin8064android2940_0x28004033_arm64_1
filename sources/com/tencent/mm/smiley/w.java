package com.tencent.mm.smiley;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class w extends vh5.l implements di5.p {
    public w(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w wVar = new w((Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        wVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (b0.f182739e == null) {
            b0.f182739e = b0.a(b0.f182735a);
        }
        kotlinx.coroutines.sync.d dVar = b0.f182738d;
        if (((kotlinx.coroutines.sync.k) dVar).a()) {
            kotlinx.coroutines.sync.c.b(dVar, null, 1, null);
        }
        m2.j("MicroMsg.EmojiOcrService", "resume successfully", null);
        return oh5.f0.f319900a;
    }
}
