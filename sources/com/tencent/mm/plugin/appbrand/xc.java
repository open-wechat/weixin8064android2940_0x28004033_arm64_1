package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class xc implements com.tencent.mm.plugin.appbrand.jsapi.z {

    /* renamed from: a */
    public final /* synthetic */ k6 f86884a;

    /* renamed from: b */
    public final /* synthetic */ dd f86885b;

    public xc(k6 k6Var, dd ddVar) {
        this.f86884a = k6Var;
        this.f86885b = ddVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z
    public final void onReady() {
        com.tencent.mm.sdk.platformtools.x3.h(new wc(this.f86884a, this.f86885b));
    }
}
