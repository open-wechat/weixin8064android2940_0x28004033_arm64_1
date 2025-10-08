package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f112569d;

    /* renamed from: e */
    public final /* synthetic */ p1 f112570e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(p1 p1Var, Continuation continuation) {
        super(2, continuation);
        this.f112570e = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f112570e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112569d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var = this.f112570e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) p1Var.getStore().business(zd2.z0.class)).f444365i;
            m1 m1Var = new m1(p1Var);
            this.f112569d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(m1Var, this) == aVar) {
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
