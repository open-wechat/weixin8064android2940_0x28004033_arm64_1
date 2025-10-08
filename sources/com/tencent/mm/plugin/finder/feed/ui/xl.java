package com.tencent.mm.plugin.finder.feed.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class xl implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderWxSettingUI f104902d;

    public xl(FinderWxSettingUI finderWxSettingUI) {
        this.f104902d = finderWxSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f104902d.finish();
        return true;
    }
}
