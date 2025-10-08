package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f84858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c0 f84859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84860f;

    public h0(AppBrandLauncherRecentsList appBrandLauncherRecentsList, o1 o1Var, androidx.recyclerview.widget.c0 c0Var) {
        this.f84860f = appBrandLauncherRecentsList;
        this.f84858d = o1Var;
        this.f84859e = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84860f;
        LoadMoreRecyclerView loadMoreRecyclerView = appBrandLauncherRecentsList.f84784w;
        if (loadMoreRecyclerView == null || !loadMoreRecyclerView.isAttachedToWindow()) {
            return;
        }
        if (appBrandLauncherRecentsList.f84784w.D0()) {
            r0 r0Var = appBrandLauncherRecentsList.B;
            r0Var.sendMessage(r0Var.obtainMessage(2, this));
            return;
        }
        appBrandLauncherRecentsList.f84788z.clear();
        appBrandLauncherRecentsList.f84788z.addAll(this.f84858d);
        x3.m(-8);
        this.f84859e.a(appBrandLauncherRecentsList.S);
    }
}
