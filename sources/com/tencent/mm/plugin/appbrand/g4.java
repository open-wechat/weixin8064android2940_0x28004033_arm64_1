package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class g4 implements lz.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ je.c f73751a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3 f73752b;

    public g4(h3 h3Var, je.c cVar) {
        this.f73752b = h3Var;
        this.f73751a = cVar;
    }

    @Override // lz.g
    public void a(sv4.c cVar) {
        this.f73751a.a();
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f73752b.f73817b.f70470m, KSProcessWeAppLaunch.stepInstallLibraries);
    }
}
