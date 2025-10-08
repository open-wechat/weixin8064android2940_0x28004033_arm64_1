package com.tencent.luggage.sdk.jsapi.component.service;

import com.eclipsesource.mmv8.V8Value;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class j1 implements d1 {

    /* renamed from: a, reason: collision with root package name */
    public final t8 f28965a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsruntime.j0 f28966b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f28967c;

    public j1(t8 env, com.tencent.mm.plugin.appbrand.jsruntime.j0 contextManager) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(contextManager, "contextManager");
        this.f28965a = env;
        this.f28966b = contextManager;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.d1
    public void a(com.tencent.mm.plugin.appbrand.jsruntime.r context) {
        kotlin.jvm.internal.o.g(context, "context");
        Object obj = this.f28967c;
        if (obj == null) {
            m2.e("MicroMsg.AppBrand.JSContextInterfaceSharer", "shareTo, sharedObject is null", null);
            return;
        }
        fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) context).x0();
        q0VarX0.getClass();
        if (obj instanceof V8Value) {
            ((fk.a) q0VarX0.f230072b).h(new fk.x0(q0VarX0, "WeixinJSContext", obj), false);
        }
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.d1
    public void b() {
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarK0 = ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28966b).K0();
        i1 i1Var = new i1(this, rVarK0);
        fk.q0 q0VarX0 = ((com.tencent.mm.plugin.appbrand.jsruntime.n) rVarK0).x0();
        q0VarX0.getClass();
        ((fk.a) q0VarX0.f230072b).h(new fk.w0(q0VarX0, "WeixinJSContext", i1Var), false);
    }
}
