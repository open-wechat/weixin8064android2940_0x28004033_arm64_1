package com.tencent.mm.plugin.fav.ui.detail;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.t4;
import wq4.tl0;

/* loaded from: classes13.dex */
public class r1 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FavoriteTextDetailUI f95187d;

    public r1(FavoriteTextDetailUI favoriteTextDetailUI) {
        this.f95187d = favoriteTextDetailUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FavoriteTextDetailUI favoriteTextDetailUI;
        vz1.d2 d2Var;
        tl0 tl0Var;
        if (menuItem.getItemId() != 1 || (d2Var = (favoriteTextDetailUI = this.f95187d).f95067o) == null || (tl0Var = d2Var.field_favProto) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.b0.e(tl0Var.f410848s);
        tw4.e1.S(favoriteTextDetailUI.getContext(), favoriteTextDetailUI.getContext().getString(R.string.st));
    }
}
