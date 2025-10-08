package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class sa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMoreOptionSettingUI f104718d;

    public sa(FinderLiveMoreOptionSettingUI finderLiveMoreOptionSettingUI) {
        this.f104718d = finderLiveMoreOptionSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104718d.onBackPressed();
        return true;
    }
}
