package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class yp extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f113718d;

    /* renamed from: e */
    public final /* synthetic */ dq f113719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp(dq dqVar, Continuation continuation) {
        super(2, continuation);
        this.f113719e = dqVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yp(this.f113719e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((yp) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113718d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dq dqVar = this.f113719e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.x0) dqVar.business(zd2.x0.class)).D;
            xp xpVar = new xp(dqVar);
            this.f113718d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(xpVar, this) == aVar) {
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
