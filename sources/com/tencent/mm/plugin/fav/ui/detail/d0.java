package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;

/* loaded from: classes13.dex */
public class d0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95115d;

    public d0(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95115d = favoriteFileDetailUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95115d;
        com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, null, x8.K0(favoriteFileDetailUI.G.f416077d) ? favoriteFileDetailUI.getString(R.string.f48489hf5) : favoriteFileDetailUI.G.f416077d, null);
        tw4.e1.S(favoriteFileDetailUI, favoriteFileDetailUI.getString(R.string.f46332st));
    }
}
