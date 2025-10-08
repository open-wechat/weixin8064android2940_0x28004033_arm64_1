package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public class f0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f84844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84845e;

    public f0(AppBrandLauncherRecentsList appBrandLauncherRecentsList, Runnable runnable) {
        this.f84845e = appBrandLauncherRecentsList;
        this.f84844d = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84845e;
        appBrandLauncherRecentsList.f84784w.getViewTreeObserver().removeOnPreDrawListener(this);
        appBrandLauncherRecentsList.f84784w.post(this.f84844d);
        return false;
    }
}
