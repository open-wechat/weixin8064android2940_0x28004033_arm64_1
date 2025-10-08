package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class vp extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f113460d;

    /* renamed from: e */
    public final /* synthetic */ dq f113461e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp(dq dqVar, Continuation continuation) {
        super(2, continuation);
        this.f113461e = dqVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vp(this.f113461e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((vp) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113460d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dq dqVar = this.f113461e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) dqVar.business(zd2.z0.class)).f444367n;
            up upVar = new up(dqVar);
            this.f113460d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(upVar, this) == aVar) {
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
