package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ax extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f111280d;

    /* renamed from: e */
    public final /* synthetic */ gx f111281e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax(gx gxVar, Continuation continuation) {
        super(2, continuation);
        this.f111281e = gxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ax(this.f111281e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((ax) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111280d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            gx gxVar = this.f111281e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.l1) gxVar.business(zd2.l1.class)).f443907i;
            zw zwVar = new zw(gxVar);
            this.f111280d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(zwVar, this) == aVar) {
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
