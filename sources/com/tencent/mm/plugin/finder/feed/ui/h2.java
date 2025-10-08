package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes2.dex */
public final class h2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFavFeedUI f104348d;

    public h2(FinderFavFeedUI finderFavFeedUI) {
        this.f104348d = finderFavFeedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104348d.onBackPressed();
        return true;
    }
}
