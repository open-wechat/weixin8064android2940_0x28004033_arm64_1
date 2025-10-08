package com.tencent.mm.plugin.appbrand.ui.recents;

/* loaded from: classes8.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f84877d;

    public k0(l0 l0Var) {
        this.f84877d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84877d.f84886d;
        if (appBrandLauncherRecentsList.f84784w.C) {
            appBrandLauncherRecentsList.I.f84800u = false;
        }
    }
}
