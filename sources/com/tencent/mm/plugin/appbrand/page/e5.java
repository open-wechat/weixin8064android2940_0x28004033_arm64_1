package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class e5 implements com.tencent.mm.plugin.appbrand.s9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f81505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l5 f81506b;

    public e5(l5 l5Var, String str) {
        this.f81506b = l5Var;
        this.f81505a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void b() {
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void d() {
        l5 l5Var = this.f81506b;
        if (l5Var.getRuntime() != null) {
            l5Var.P(this.f81505a);
        }
    }
}
