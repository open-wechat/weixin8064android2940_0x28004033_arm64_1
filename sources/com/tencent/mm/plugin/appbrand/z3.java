package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class z3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f86925d;

    public z3(h3 h3Var) {
        this.f86925d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f86925d.f73819d) {
            return;
        }
        if (this.f86925d.f73822g == null) {
            try {
                com.tencent.mm.plugin.appbrand.report.quality.c.a(this.f86925d.f73817b).E = com.tencent.mm.plugin.appbrand.report.quality.m0.CreateOnRuntimeInit;
            } catch (Exception unused) {
            }
        }
        this.f86925d.h("countDown == 0, notify process ready", new Object[0]);
        this.f86925d.d();
    }
}
