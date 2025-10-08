package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w4 f110943e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(w4 w4Var, Continuation continuation) {
        super(2, continuation);
        this.f110943e = w4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s4(this.f110943e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((s4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110942d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w4 w4Var = this.f110943e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) w4Var.getStore().business(zd2.z0.class)).f444365i;
            r4 r4Var = new r4(w4Var);
            this.f110942d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(r4Var, this) == aVar) {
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
