package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class s6 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f83360b;

    public s6(k6 k6Var) {
        this.f83360b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "WaitForPrefetchGetSettingAuthInfoApplier";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        this.f83360b.f79164l2 = new ts4.a(1, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.s6$$a
            @Override // java.lang.Runnable
            public final void run() {
                k6 k6Var = this.f83361d.f83360b;
                k6Var.f1(new com.tencent.mm.plugin.appbrand.launching.xa(k6Var));
            }
        });
        d();
    }
}
