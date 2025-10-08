package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zj0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mk0 f109305d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj0(mk0 mk0Var, Continuation continuation) {
        super(2, continuation);
        this.f109305d = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zj0(this.f109305d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        mk0 mk0Var = this.f109305d;
        qb2.dd ddVarV0 = mk0Var.V0();
        if (ddVarV0 == null) {
            return null;
        }
        ((qb2.e4) ddVarV0).P(System.currentTimeMillis(), new yj0(mk0Var));
        return oh5.f0.f319900a;
    }
}
