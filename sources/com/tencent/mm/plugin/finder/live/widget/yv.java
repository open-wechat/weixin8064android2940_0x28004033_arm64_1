package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class yv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fw f113731e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv(fw fwVar, Continuation continuation) {
        super(2, continuation);
        this.f113731e = fwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new yv(this.f113731e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((yv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113730d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fw fwVar = this.f113731e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) fwVar.business(zd2.z0.class)).f444362f;
            xv xvVar = new xv(fwVar);
            this.f113730d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(xvVar, this) == aVar) {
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
