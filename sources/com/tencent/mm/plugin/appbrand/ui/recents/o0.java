package com.tencent.mm.plugin.appbrand.ui.recents;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f84903d;

    /* renamed from: e */
    public final /* synthetic */ p0 f84904e;

    public o0(p0 p0Var, ArrayList arrayList) {
        this.f84904e = p0Var;
        this.f84903d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0 p0Var = this.f84904e;
        LoadMoreRecyclerView loadMoreRecyclerView = p0Var.f84908d.f84784w;
        if (loadMoreRecyclerView == null || !loadMoreRecyclerView.f7589x) {
            return;
        }
        if (!loadMoreRecyclerView.D0()) {
            AppBrandLauncherRecentsList.W(p0Var.f84908d, this.f84903d);
        } else {
            r0 r0Var = p0Var.f84908d.B;
            r0Var.sendMessage(r0Var.obtainMessage(2, this));
        }
    }
}
