package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class lo extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112432d;

    /* renamed from: e */
    public final /* synthetic */ so f112433e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(so soVar, Continuation continuation) {
        super(2, continuation);
        this.f112433e = soVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lo(this.f112433e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((lo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112432d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            so soVar = this.f112433e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) soVar.business(zd2.z0.class)).f444369p;
            ko koVar = new ko(soVar);
            this.f112432d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(koVar, this) == aVar) {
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
