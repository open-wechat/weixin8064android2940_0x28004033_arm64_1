package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;

/* loaded from: classes8.dex */
public class d7 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f73141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f73142e;

    public d7(k6 k6Var, e3 e3Var) {
        this.f73142e = k6Var;
        this.f73141d = e3Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f73141d.d();
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f73142e.f70470m, KSProcessWeAppLaunch.stepPrepareMainProcess);
        return oh5.f0.f319900a;
    }
}
