package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class l1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteTextDetailUI f95162d;

    public l1(FavoriteTextDetailUI favoriteTextDetailUI) {
        this.f95162d = favoriteTextDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f95162d.finish();
        return true;
    }
}
