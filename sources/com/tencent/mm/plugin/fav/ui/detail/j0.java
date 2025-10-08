package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteImgDetailUI f95149d;

    public j0(FavoriteImgDetailUI favoriteImgDetailUI) {
        this.f95149d = favoriteImgDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f95149d.finish();
        return true;
    }
}
