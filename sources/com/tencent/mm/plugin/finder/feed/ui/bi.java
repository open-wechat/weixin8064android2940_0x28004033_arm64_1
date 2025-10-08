package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class bi implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectIdentityUI f103974d;

    public bi(FinderSelectIdentityUI finderSelectIdentityUI) {
        this.f103974d = finderSelectIdentityUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f103974d.onBackPressed();
        return true;
    }
}
