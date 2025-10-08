package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.t02;

/* loaded from: classes.dex */
public final class sj0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f108291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mk0 f108292e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f108291d = hVar;
        this.f108292e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sj0(this.f108291d, continuation, this.f108292e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        sj0 sj0Var = (sj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        sj0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        mk0 mk0Var = this.f108292e;
        tw4.u7.h(mk0Var.f3734d.getContext(), "\u5df2\u5b8c\u6210");
        zd2.v6 v6Var = (zd2.v6) mk0Var.P0(zd2.v6.class);
        t02 t02Var = new t02();
        t02Var.set(0, Boolean.TRUE);
        v6Var.f444273f.postValue(t02Var);
        mk0Var.u1().a();
        return oh5.f0.f319900a;
    }
}
