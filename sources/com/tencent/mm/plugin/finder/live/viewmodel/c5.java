package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110532d;

    /* renamed from: e */
    public final /* synthetic */ i5 f110533e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(i5 i5Var, Continuation continuation) {
        super(2, continuation);
        this.f110533e = i5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c5(this.f110533e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110532d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i5 i5Var = this.f110533e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) i5Var.business(zd2.z0.class)).f444371r;
            b5 b5Var = new b5(i5Var);
            this.f110532d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(b5Var, this) == aVar) {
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
