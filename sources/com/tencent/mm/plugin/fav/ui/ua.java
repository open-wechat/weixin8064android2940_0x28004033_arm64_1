package com.tencent.mm.plugin.fav.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class ua implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95807d;

    public ua(FavoriteIndexUI favoriteIndexUI) {
        this.f95807d = favoriteIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        FavoriteIndexUI favoriteIndexUI = this.f95807d;
        if (favoriteIndexUI.P.f94919q) {
            favoriteIndexUI.h7();
            return true;
        }
        favoriteIndexUI.finish();
        return true;
    }
}
