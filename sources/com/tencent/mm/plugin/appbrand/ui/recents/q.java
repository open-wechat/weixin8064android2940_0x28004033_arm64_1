package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* loaded from: classes8.dex */
public class q extends RecentsRecyclerView {

    /* renamed from: b2, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84909b2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppBrandLauncherRecentsList appBrandLauncherRecentsList, Context context) {
        super(context);
        this.f84909b2 = appBrandLauncherRecentsList;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView
    public LinearLayoutManager j1() {
        return this.f84909b2.f84785x;
    }
}
