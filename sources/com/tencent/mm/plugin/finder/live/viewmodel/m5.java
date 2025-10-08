package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110798d;

    /* renamed from: e */
    public final /* synthetic */ s5 f110799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(s5 s5Var, Continuation continuation) {
        super(2, continuation);
        this.f110799e = s5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m5(this.f110799e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((m5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110798d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s5 s5Var = this.f110799e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) s5Var.business(zd2.z0.class)).f444362f;
            l5 l5Var = new l5(s5Var);
            this.f110798d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(l5Var, this) == aVar) {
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
