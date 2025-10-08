package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84910d;

    public q0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84910d = appBrandLauncherRecentsList;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherRecentsList.X(this.f84910d);
    }
}
