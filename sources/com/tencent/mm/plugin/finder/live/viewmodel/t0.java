package com.tencent.mm.plugin.finder.live.viewmodel;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import qb2.yb;

/* loaded from: classes3.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f110951d;

    /* renamed from: e */
    public final /* synthetic */ a1 f110952e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f110952e = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f110952e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objT2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110951d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            nc ncVar = nc.f334681a;
            a1 a1Var = this.f110952e;
            boolean z16 = a1Var.f110479z;
            s0 s0Var = new s0(a1Var);
            this.f110951d = 1;
            tb2.e eVar = nc.E;
            if (eVar == null || (objT2 = md2.k4.f304092a.t2(eVar, new yb(eVar, z16, s0Var), this)) != aVar) {
                objT2 = f0Var;
            }
            if (objT2 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
