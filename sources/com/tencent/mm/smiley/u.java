package com.tencent.mm.smiley;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f182909d;

    public u(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new u((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f182909d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.sync.d dVar = b0.f182738d;
            this.f182909d = 1;
            if (kotlinx.coroutines.sync.c.a(dVar, null, this, 1, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.EmojiOcrService", "pause successfully", null);
        al4.e eVar = b0.f182739e;
        if (eVar != null) {
            eVar.e();
        }
        b0.f182739e = null;
        return oh5.f0.f319900a;
    }
}
