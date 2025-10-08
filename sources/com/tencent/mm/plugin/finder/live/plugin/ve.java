package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ve extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f108672e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(vf vfVar, Continuation continuation) {
        super(2, continuation);
        this.f108672e = vfVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ve(this.f108672e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((ve) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108671d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vf vfVar = this.f108672e;
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.v0) vfVar.S0().a(zd2.v0.class)).P1;
            ue ueVar = new ue(vfVar);
            this.f108671d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(ueVar, this) == aVar) {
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
