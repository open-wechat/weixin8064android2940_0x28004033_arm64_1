package com.tencent.mm.plugin.finder.viewmodel.component;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y40 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a50 f128355d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y40(a50 a50Var, Continuation continuation) {
        super(2, continuation);
        this.f128355d = a50Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y40(this.f128355d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y40 y40Var = (y40) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        y40Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a50 a50Var = this.f128355d;
        long j16 = a50Var.f125704p;
        a50Var.f125703o = j16;
        a50Var.f125705q = true;
        a50.B3(a50Var, j16, 0, 0, true);
        this.f128355d.D3("playLoopHandler");
        return oh5.f0.f319900a;
    }
}
