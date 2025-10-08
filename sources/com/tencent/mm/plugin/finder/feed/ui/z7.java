package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class z7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorSettingUI f104955d;

    public z7(FinderLiveAnchorSettingUI finderLiveAnchorSettingUI) {
        this.f104955d = finderLiveAnchorSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104955d.onBackPressed();
        return true;
    }
}
