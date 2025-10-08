package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110484d;

    /* renamed from: e */
    public final /* synthetic */ i5 f110485e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(i5 i5Var, Continuation continuation) {
        super(2, continuation);
        this.f110485e = i5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a5(this.f110485e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110484d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i5 i5Var = this.f110485e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) i5Var.business(zd2.z0.class)).f444370q;
            z4 z4Var = new z4(i5Var);
            this.f110484d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(z4Var, this) == aVar) {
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
