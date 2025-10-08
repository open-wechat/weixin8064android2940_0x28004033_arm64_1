package com.tencent.mm.smiley;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f182728d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f182729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f182729e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f182729e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f182728d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            al4.e eVar = b0.f182739e;
            if (eVar != null) {
                eVar.e();
            }
            b0.f182739e = null;
            m2.j("MicroMsg.EmojiOcrService", "try to stop recognize thread", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            z zVar = new z(this.f182729e, null);
            this.f182728d = 1;
            if (kotlinx.coroutines.l.g(o0Var, zVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
