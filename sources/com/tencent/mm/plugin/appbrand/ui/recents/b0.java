package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84806d;

    public b0(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84806d = appBrandLauncherRecentsList;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f84806d.f84788z.size();
        if (size > 0) {
            this.f84806d.f84788z.clear();
            this.f84806d.f84787y.notifyItemRangeRemoved(0, size);
        }
        AppBrandLauncherRecentsList.X(this.f84806d);
        synchronized (this.f84806d.R) {
            this.f84806d.R.notifyAll();
        }
    }
}
