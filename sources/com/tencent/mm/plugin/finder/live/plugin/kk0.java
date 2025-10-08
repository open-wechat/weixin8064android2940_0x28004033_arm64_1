package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class kk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f107191e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f107190d = hVar;
        this.f107191e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kk0(this.f107190d, continuation, this.f107191e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        kk0 kk0Var = (kk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        kk0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        mk0 mk0Var = this.f107191e;
        tw4.u7.h(mk0Var.f3734d.getContext(), "\u5df2\u5b8c\u6210");
        mk0Var.u1().a();
        return oh5.f0.f319900a;
    }
}
