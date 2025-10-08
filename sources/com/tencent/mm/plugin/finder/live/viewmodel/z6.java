package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111101d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f111102e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(w7 w7Var, Continuation continuation) {
        super(2, continuation);
        this.f111102e = w7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z6(this.f111102e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.i2 i2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111101d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w7 w7Var = this.f111102e;
            com.tencent.mm.plugin.finder.live.plugin.i iVar = w7Var.f111027g;
            if (iVar == null || (i2Var = ((zd2.z0) iVar.P0(zd2.z0.class)).f444362f) == null) {
                return oh5.f0.f319900a;
            }
            y6 y6Var = new y6(w7Var);
            this.f111101d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(y6Var, this) == aVar) {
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
