package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qp extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112948d;

    /* renamed from: e */
    public final /* synthetic */ rp f112949e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp(rp rpVar, Continuation continuation) {
        super(2, continuation);
        this.f112949e = rpVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qp(this.f112949e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((qp) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112948d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rp rpVar = this.f112949e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) rpVar.getStore().business(zd2.z0.class)).f444365i;
            pp ppVar = new pp(rpVar);
            this.f112948d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(ppVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
