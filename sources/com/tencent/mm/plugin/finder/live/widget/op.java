package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class op extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112731d;

    /* renamed from: e */
    public final /* synthetic */ rp f112732e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op(rp rpVar, Continuation continuation) {
        super(2, continuation);
        this.f112732e = rpVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new op(this.f112732e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((op) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112731d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rp rpVar = this.f112732e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) rpVar.getStore().business(zd2.z0.class)).f444362f;
            np npVar = new np(rpVar);
            this.f112731d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(npVar, this) == aVar) {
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
