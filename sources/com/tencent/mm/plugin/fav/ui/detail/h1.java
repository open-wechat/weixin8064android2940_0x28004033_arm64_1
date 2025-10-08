package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class h1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteSightDetailUI f95140d;

    public h1(FavoriteSightDetailUI favoriteSightDetailUI) {
        this.f95140d = favoriteSightDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f95140d.getContext(), 1, false);
        i1Var.f198461i = new d1(this);
        i1Var.f198469q = new g1(this);
        i1Var.u();
        return true;
    }
}
