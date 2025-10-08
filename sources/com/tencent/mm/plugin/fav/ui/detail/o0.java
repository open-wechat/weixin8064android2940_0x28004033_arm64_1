package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ long f95174d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteImgDetailUI f95175e;

    public o0(FavoriteImgDetailUI favoriteImgDetailUI, long j16) {
        this.f95175e = favoriteImgDetailUI;
        this.f95174d = j16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f95175e.getContext(), 1, false);
        i1Var.f198461i = new k0(this);
        i1Var.f198469q = new n0(this);
        i1Var.u();
        return true;
    }
}
