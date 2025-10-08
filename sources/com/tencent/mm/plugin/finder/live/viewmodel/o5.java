package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110841d;

    /* renamed from: e */
    public final /* synthetic */ s5 f110842e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(s5 s5Var, Continuation continuation) {
        super(2, continuation);
        this.f110842e = s5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o5(this.f110842e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((o5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110841d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s5 s5Var = this.f110842e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) s5Var.business(zd2.z0.class)).f444372s;
            n5 n5Var = new n5(s5Var);
            this.f110841d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(n5Var, this) == aVar) {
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
