package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class ei implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfFeedLikeListUI f104221d;

    public ei(FinderSelfFeedLikeListUI finderSelfFeedLikeListUI) {
        this.f104221d = finderSelfFeedLikeListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104221d.finish();
        return true;
    }
}
