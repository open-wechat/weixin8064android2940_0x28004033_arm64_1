package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class b8 extends e3 {

    /* renamed from: b */
    public volatile com.tencent.mm.plugin.appbrand.launching.t1 f72356b;

    /* renamed from: c */
    public final /* synthetic */ k6 f72357c;

    public b8(k6 k6Var) {
        this.f72357c = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void a() {
        if (this.f72356b != null) {
            ((com.tencent.mm.plugin.appbrand.launching.w1) this.f72356b).a();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "stepWaitForCommLibConfirm";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f72357c.f70470m, KSProcessWeAppLaunch.stepWaitForCommLibConfirm);
        this.f72356b = com.tencent.mm.plugin.appbrand.launching.d2.a(this.f72357c, new a8(this, this));
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public boolean e() {
        return false;
    }
}
