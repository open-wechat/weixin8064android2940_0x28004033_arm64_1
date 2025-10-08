package com.tencent.mm.plugin.appbrand;

import android.util.Log;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class p3 implements s9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q3 f81268a;

    public p3(q3 q3Var) {
        this.f81268a = q3Var;
    }

    public final void a() {
        h3 h3Var = this.f81268a.f82637f.f83355a;
        h3Var.h("reportXWebPreInit mProcessExpired[%b]", Boolean.valueOf(h3Var.f73819d));
        if (this.f81268a.f82637f.f83355a.f73819d) {
            return;
        }
        this.f81268a.f82635d.resume();
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.f83077a.n(false, this.f81268a.f82637f.f83355a.f73817b.f70470m, this.f81268a.f82636e, com.tencent.mm.plugin.appbrand.report.i1.a(null));
            com.tencent.mm.plugin.appbrand.performance.m.e(this.f81268a.f82637f.f83355a.f73817b.f70470m, "Native", "X5Prepare", "X", this.f81268a.f82636e, System.currentTimeMillis(), null);
        } catch (Throwable th6) {
            this.f81268a.f82637f.f83355a.g("reportXWebPreInit exception stack %s", Log.getStackTraceString(th6));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void b() {
        com.tencent.mm.plugin.appbrand.keylogger.w.b(this.f81268a.f82637f.f83355a.f73817b.f70470m, KSProcessWeAppLaunch.stepPrepareWebView);
        a();
    }

    @Override // com.tencent.mm.plugin.appbrand.s9
    public void d() {
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f81268a.f82637f.f83355a.f73817b.f70470m, KSProcessWeAppLaunch.stepPrepareWebView);
        a();
    }
}
