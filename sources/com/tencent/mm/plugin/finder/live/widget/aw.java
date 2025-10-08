package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class aw extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f111278d;

    /* renamed from: e */
    public final /* synthetic */ fw f111279e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(fw fwVar, Continuation continuation) {
        super(2, continuation);
        this.f111279e = fwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new aw(this.f111279e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((aw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111278d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fw fwVar = this.f111279e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.x0) fwVar.business(zd2.x0.class)).E;
            zv zvVar = new zv(fwVar);
            this.f111278d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(zvVar, this) == aVar) {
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
