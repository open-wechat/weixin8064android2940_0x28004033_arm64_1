package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class po extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112837d;

    /* renamed from: e */
    public final /* synthetic */ so f112838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po(so soVar, Continuation continuation) {
        super(2, continuation);
        this.f112838e = soVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new po(this.f112838e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((po) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112837d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            so soVar = this.f112838e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) soVar.business(zd2.z0.class)).f444362f;
            oo ooVar = new oo(soVar);
            this.f112837d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(ooVar, this) == aVar) {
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
