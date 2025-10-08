package com.tencent.mm.plugin.appbrand.ui.recents;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84941d;

    public x(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84941d = appBrandLauncherRecentsList;
    }

    @Override // java.lang.Runnable
    public void run() {
        LoadMoreRecyclerView loadMoreRecyclerView;
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84941d;
        View view = appBrandLauncherRecentsList.H.f84846a;
        if (view == null || view.getHeight() <= 0 || (loadMoreRecyclerView = appBrandLauncherRecentsList.f84784w) == null) {
            return;
        }
        try {
            loadMoreRecyclerView.scrollBy(0, appBrandLauncherRecentsList.H.f84846a.getHeight());
        } catch (IndexOutOfBoundsException e16) {
            m2.e("MicroMsg.AppBrandLauncherRecentsList", "makeFooterFullyVisible scrollBy e=%s", e16);
        }
    }
}
