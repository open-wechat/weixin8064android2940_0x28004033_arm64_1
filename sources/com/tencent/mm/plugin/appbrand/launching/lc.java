package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class lc implements com.tencent.mm.plugin.appbrand.service.a5 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f79893a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.a5 f79894b;

    public lc(oc ocVar, com.tencent.mm.plugin.appbrand.service.a5 a5Var) {
        this.f79894b = a5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.a5
    public void d() {
        if (this.f79893a) {
            return;
        }
        this.f79893a = true;
        com.tencent.mm.plugin.appbrand.service.a5 a5Var = this.f79894b;
        if (a5Var != null) {
            a5Var.d();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.a5
    public void e() {
        if (this.f79893a) {
            return;
        }
        this.f79893a = true;
        com.tencent.mm.plugin.appbrand.service.a5 a5Var = this.f79894b;
        if (a5Var != null) {
            a5Var.e();
        }
    }
}
