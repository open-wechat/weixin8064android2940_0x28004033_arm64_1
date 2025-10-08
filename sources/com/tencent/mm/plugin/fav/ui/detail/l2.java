package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class l2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteVoiceDetailUI f95163d;

    public l2(FavoriteVoiceDetailUI favoriteVoiceDetailUI) {
        this.f95163d = favoriteVoiceDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f95163d.getContext(), 1, false);
        i1Var.f198461i = new h2(this);
        i1Var.f198469q = new k2(this);
        i1Var.u();
        return true;
    }
}
