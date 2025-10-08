package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes13.dex */
public class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f95105d;

    /* renamed from: e */
    public final /* synthetic */ boolean f95106e;

    /* renamed from: f */
    public final /* synthetic */ int f95107f;

    /* renamed from: g */
    public final /* synthetic */ FavoriteFileDetailUI f95108g;

    public c0(FavoriteFileDetailUI favoriteFileDetailUI, boolean z16, boolean z17, int i16) {
        this.f95108g = favoriteFileDetailUI;
        this.f95105d = z16;
        this.f95106e = z17;
        this.f95107f = i16;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        boolean z16 = this.f95105d;
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95108g;
        if ((!z16 || favoriteFileDetailUI.I.b(favoriteFileDetailUI.G) || favoriteFileDetailUI.G.O1 != 0) && !this.f95106e) {
            return false;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) favoriteFileDetailUI.getContext(), 1, false);
        i1Var.f198461i = new x(this);
        i1Var.f198469q = new b0(this);
        i1Var.u();
        return true;
    }
}
