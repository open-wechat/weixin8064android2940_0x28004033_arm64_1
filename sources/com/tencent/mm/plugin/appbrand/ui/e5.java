package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;

/* loaded from: classes6.dex */
public class e5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherUI f84450d;

    public e5(AppBrandLauncherUI appBrandLauncherUI) {
        this.f84450d = appBrandLauncherUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherUI.Fragment fragmentK6;
        AppBrandLauncherUI appBrandLauncherUI = this.f84450d;
        if (appBrandLauncherUI.activityHasDestroyed() || appBrandLauncherUI.isFinishing() || (fragmentK6 = appBrandLauncherUI.K6()) == null) {
            return;
        }
        fragmentK6.O();
    }
}
