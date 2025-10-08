package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes6.dex */
public final class ja implements com.tencent.mm.plugin.appbrand.jsapi.z {

    /* renamed from: a */
    public final /* synthetic */ h7 f81691a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.webview.o f81692b;

    public ja(h7 h7Var, com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar) {
        this.f81691a = h7Var;
        this.f81692b = oVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z
    public void onReady() {
        h7 h7Var = this.f81691a;
        Object objP0 = h7Var.P0(db1.f.class);
        la laVar = objP0 instanceof la ? (la) objP0 : null;
        if (laVar != null) {
            laVar.m(this.f81692b);
        }
        h7Var.u0(this);
    }
}
