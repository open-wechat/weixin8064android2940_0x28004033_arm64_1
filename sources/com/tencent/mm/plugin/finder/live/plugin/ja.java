package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ja extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107063d;

    /* renamed from: e */
    public final /* synthetic */ ka f107064e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(ka kaVar, Continuation continuation) {
        super(2, continuation);
        this.f107064e = kaVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ja(this.f107064e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((ja) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107063d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ka kaVar = this.f107064e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) kaVar.P0(zd2.z0.class)).f444369p;
            ia iaVar = new ia(kaVar);
            this.f107063d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(iaVar, this) == aVar) {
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
