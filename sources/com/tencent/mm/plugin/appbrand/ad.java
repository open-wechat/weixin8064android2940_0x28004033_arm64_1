package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class ad implements oc {

    /* renamed from: a */
    public final /* synthetic */ k6 f70576a;

    /* renamed from: b */
    public final /* synthetic */ dd f70577b;

    public ad(k6 k6Var, dd ddVar) {
        this.f70576a = k6Var;
        this.f70577b = ddVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.oc
    public final void a() {
        k6 k6Var = this.f70576a;
        k6Var.d0().post(new zc(k6Var, this.f70577b));
    }
}
