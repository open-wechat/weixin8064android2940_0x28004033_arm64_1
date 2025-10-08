package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class nc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveSelfLotteryHistoryResultUI f104563d;

    public nc(FinderLiveSelfLotteryHistoryResultUI finderLiveSelfLotteryHistoryResultUI) {
        this.f104563d = finderLiveSelfLotteryHistoryResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104563d.onBackPressed();
        return true;
    }
}
