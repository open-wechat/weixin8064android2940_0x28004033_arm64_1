package com.tencent.mm.plugin.appbrand.ui.recents;

import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;

/* loaded from: classes8.dex */
public class n implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84898d;

    public n(AppBrandLauncherRecentsList appBrandLauncherRecentsList) {
        this.f84898d = appBrandLauncherRecentsList;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        LoadMoreRecyclerView loadMoreRecyclerView;
        Looper.myQueue().removeIdleHandler(this);
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84898d;
        if (appBrandLauncherRecentsList.Z || (loadMoreRecyclerView = appBrandLauncherRecentsList.f84784w) == null) {
            return false;
        }
        try {
            loadMoreRecyclerView.setLayoutFrozen(true);
            return false;
        } catch (IllegalStateException unused) {
            return false;
        }
    }
}
