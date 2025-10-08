package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;

/* loaded from: classes8.dex */
public class u implements me1.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84928a;

    public u(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84928a = appBrandLauncherRecentsList;
    }

    @Override // me1.j
    public void a(LoadMoreRecyclerView loadMoreRecyclerView, androidx.recyclerview.widget.c2 c2Var) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84928a;
        ThreeDotsLoadingView threeDotsLoadingView = appBrandLauncherRecentsList.H.f84847b;
        if (threeDotsLoadingView != null && threeDotsLoadingView.isShown()) {
            AppBrandLauncherRecentsList.Y(appBrandLauncherRecentsList);
            return;
        }
        a2 a2Var = appBrandLauncherRecentsList.I;
        if (a2Var.f84800u) {
            a2Var.I(new t(this));
        }
    }
}
