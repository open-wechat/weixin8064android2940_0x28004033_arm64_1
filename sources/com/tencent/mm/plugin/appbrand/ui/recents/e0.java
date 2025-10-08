package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84839d;

    public e0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84839d = appBrandLauncherRecentsList;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherRecentsList.Z(this.f84839d);
    }
}
