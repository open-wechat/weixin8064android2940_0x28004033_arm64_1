package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f73135d;

    public d2(AppBrandRuntime appBrandRuntime) {
        this.f73135d = appBrandRuntime;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f73135d.f70470m, KSProcessWeAppLaunch.stepServiceInit);
        com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f73135d.f70470m, KSProcessWeAppLaunch.stepServiceInit_Game);
        this.f73135d.f70473p.t0();
    }
}
