package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;
import vz1.u2;
import vz1.y2;

/* loaded from: classes13.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95180d;

    public q(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95180d = favoriteFileDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        u2 u2Var = u2.LeavelFullScreen;
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95180d;
        y2.b(u2Var, favoriteFileDetailUI.F);
        y02.a aVar = favoriteFileDetailUI.V;
        if (aVar != null && aVar.U(1, false)) {
            return true;
        }
        t02.a aVar2 = favoriteFileDetailUI.U;
        if (aVar2 != null && aVar2.p2(1)) {
            return true;
        }
        favoriteFileDetailUI.finish();
        return true;
    }
}
