package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sn1;
import wq4.t02;

/* loaded from: classes.dex */
public final class pj0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f107856d;

    /* renamed from: e */
    public final /* synthetic */ mk0 f107857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj0(m82.h hVar, Continuation continuation, mk0 mk0Var) {
        super(2, continuation);
        this.f107856d = hVar;
        this.f107857e = mk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pj0(this.f107856d, continuation, this.f107857e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        pj0 pj0Var = (pj0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        pj0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        sn1 sn1Var = (sn1) ((m82.i) this.f107856d).f303345b;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishPanelPlug", "anchor checkWishEnable is_active: " + sn1Var.getBoolean(5), null);
        zd2.v6 v6Var = (zd2.v6) this.f107857e.P0(zd2.v6.class);
        t02 t02Var = new t02();
        t02Var.set(0, Boolean.valueOf(sn1Var.getBoolean(5)));
        v6Var.f444273f.postValue(t02Var);
        return oh5.f0.f319900a;
    }
}
