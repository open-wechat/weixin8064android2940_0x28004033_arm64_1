package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class c8 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f72616b;

    public c8(k6 k6Var) {
        this.f72616b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "startPrepareMainProcess";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        k6 k6Var = this.f72616b;
        boolean z16 = k6.W2;
        com.tencent.mm.plugin.appbrand.keylogger.w.g(k6Var.f70470m, KSProcessWeAppLaunch.stepPrepareMainProcess);
        com.tencent.mm.plugin.appbrand.ipc.y.a(new d7(k6Var, this), k6Var);
    }
}
