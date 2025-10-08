package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public class s implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f84918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84919e;

    public s(AppBrandLauncherRecentsList appBrandLauncherRecentsList, Runnable runnable) {
        this.f84919e = appBrandLauncherRecentsList;
        this.f84918d = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f84919e.E.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f84918d.run();
        return false;
    }
}
