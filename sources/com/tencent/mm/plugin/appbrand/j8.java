package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class j8 extends e3 {

    /* renamed from: b */
    public final w5 f74059b;

    /* renamed from: c */
    public volatile com.tencent.mm.plugin.appbrand.launching.r1 f74060c;

    /* renamed from: d */
    public volatile boolean f74061d = false;

    /* renamed from: e */
    public final /* synthetic */ k6 f74062e;

    public j8(k6 k6Var, w5 w5Var) {
        this.f74062e = k6Var;
        this.f74059b = w5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void a() {
        this.f74061d = true;
        com.tencent.mm.plugin.appbrand.launching.r1 r1Var = this.f74060c;
        if (r1Var != null) {
            r1Var.b();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "ResourcePrepareProcess";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        k6 k6Var = this.f74062e;
        k6Var.c("ResourcePrepareProcess.prepare()", new Object[0]);
        com.tencent.mm.plugin.appbrand.launching.d2.a(k6Var, new i8(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public boolean e() {
        return false;
    }
}
