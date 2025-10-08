package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107377d;

    /* renamed from: e */
    public final /* synthetic */ n0 f107378e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f107378e = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f107378e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107377d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zd2.o6 o6Var = (zd2.o6) this.f107378e.P0(zd2.o6.class);
            this.f107377d = 1;
            if (o6Var.A3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
