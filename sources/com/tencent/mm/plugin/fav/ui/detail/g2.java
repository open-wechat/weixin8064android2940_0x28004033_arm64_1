package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class g2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteVoiceDetailUI f95134d;

    public g2(FavoriteVoiceDetailUI favoriteVoiceDetailUI) {
        this.f95134d = favoriteVoiceDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f95134d.finish();
        return true;
    }
}
