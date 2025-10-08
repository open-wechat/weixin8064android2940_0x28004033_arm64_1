package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteSightDetailUI f95109d;

    public c1(FavoriteSightDetailUI favoriteSightDetailUI) {
        this.f95109d = favoriteSightDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f95109d.finish();
        return true;
    }
}
