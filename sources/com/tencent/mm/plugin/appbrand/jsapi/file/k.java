package com.tencent.mm.plugin.appbrand.jsapi.file;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class k extends com.tencent.mm.plugin.appbrand.jsapi.z0 {

    /* renamed from: g, reason: collision with root package name */
    public final l f76315g;

    public k(l lVar) {
        this.f76315g = lVar;
        lVar.f76317a = this;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        v vVarA = this.f76315g.a(lVar, c0Var, jSONObject);
        return c0Var.p() ? v(lVar, (com.tencent.mm.plugin.appbrand.jsruntime.t) c0Var, vVarA.f76511b, vVarA.f76510a) : x(lVar, vVarA.f76511b, vVarA.f76510a);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public final String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        return A(lVar, jSONObject, lVar.getJsRuntime());
    }
}
