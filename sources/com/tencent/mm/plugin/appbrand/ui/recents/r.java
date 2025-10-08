package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84912d;

    public r(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84912d = appBrandLauncherRecentsList;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84912d;
        if (appBrandLauncherRecentsList.f84784w.computeVerticalScrollOffset() == 0) {
            appBrandLauncherRecentsList.f84784w.scrollBy(0, appBrandLauncherRecentsList.E.getTop());
        }
    }
}
