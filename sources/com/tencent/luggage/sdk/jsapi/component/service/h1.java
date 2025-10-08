package com.tencent.luggage.sdk.jsapi.component.service;

import com.eclipsesource.mmv8.Releasable;

/* loaded from: classes8.dex */
public final class h1 implements com.tencent.mm.plugin.appbrand.jsruntime.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f28950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.r f28951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28952f;

    public h1(j1 j1Var, com.tencent.mm.plugin.appbrand.jsruntime.r rVar, Object obj) {
        this.f28950d = j1Var;
        this.f28951e = rVar;
        this.f28952f = obj;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.x
    public final void onDestroy() {
        this.f28950d.f28967c = null;
        com.tencent.mm.plugin.appbrand.jsruntime.r rVar = this.f28951e;
        Object obj = this.f28952f;
        fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVar).x0();
        q0VarX0.getClass();
        if (obj instanceof Releasable) {
            ((fk.a) q0VarX0.f230072b).h(new fk.y0(q0VarX0, obj), false);
        }
    }
}
