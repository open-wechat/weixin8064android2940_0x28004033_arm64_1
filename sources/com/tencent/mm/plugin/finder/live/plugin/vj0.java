package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.t02;

/* loaded from: classes.dex */
public final class vj0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f108748d;

    /* renamed from: e */
    public final /* synthetic */ boolean f108749e;

    /* renamed from: f */
    public final /* synthetic */ mk0 f108750f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj0(m82.h hVar, Continuation continuation, boolean z16, mk0 mk0Var) {
        super(2, continuation);
        this.f108748d = hVar;
        this.f108749e = z16;
        this.f108750f = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vj0(this.f108748d, continuation, this.f108749e, this.f108750f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        vj0 vj0Var = (vj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        vj0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f108749e;
        mk0 mk0Var = this.f108750f;
        if (z16) {
            tw4.u7.h(mk0Var.f3734d.getContext(), "\u5df2\u5220\u9664");
        }
        zd2.v6 v6Var = (zd2.v6) mk0Var.P0(zd2.v6.class);
        t02 t02Var = new t02();
        t02Var.set(0, Boolean.FALSE);
        v6Var.f444273f.postValue(t02Var);
        mk0Var.u1().B();
        return oh5.f0.f319900a;
    }
}
