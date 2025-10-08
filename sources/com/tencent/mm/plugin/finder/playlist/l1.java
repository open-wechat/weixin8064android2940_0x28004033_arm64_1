package com.tencent.mm.plugin.finder.playlist;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f115438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(t1 t1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f115437d = t1Var;
        this.f115438e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f115437d, this.f115438e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l1 l1Var = (l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f115437d.g(this.f115438e, 0);
        return oh5.f0.f319900a;
    }
}
