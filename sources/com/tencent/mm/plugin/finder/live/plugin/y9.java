package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f109114d;

    /* renamed from: e */
    public final /* synthetic */ aa f109115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y9(aa aaVar, Continuation continuation) {
        super(2, continuation);
        this.f109115e = aaVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y9(this.f109115e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109114d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f109114d = 1;
            if (kotlinx.coroutines.j1.b(8000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((zd2.e5) this.f109115e.f105948e.a(zd2.e5.class)).f443750f.postValue(null);
        return oh5.f0.f319900a;
    }
}
