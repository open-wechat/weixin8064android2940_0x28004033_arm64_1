package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class q1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteTextDetailUI f95183d;

    public q1(FavoriteTextDetailUI favoriteTextDetailUI) {
        this.f95183d = favoriteTextDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f95183d.getContext(), 1, false);
        i1Var.f198461i = new m1(this);
        i1Var.f198469q = new p1(this);
        i1Var.u();
        return true;
    }
}
