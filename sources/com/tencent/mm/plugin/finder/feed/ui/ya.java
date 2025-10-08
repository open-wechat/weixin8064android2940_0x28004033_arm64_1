package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class ya implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePersonalCenterUI f104931d;

    public ya(FinderLivePersonalCenterUI finderLivePersonalCenterUI) {
        this.f104931d = finderLivePersonalCenterUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104931d.onBackPressed();
        return true;
    }
}
