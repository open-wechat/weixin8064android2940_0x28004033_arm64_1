package com.tencent.mm.plugin.fav.ui.detail;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f95143d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteImgDetailUI f95144e;

    public i0(FavoriteImgDetailUI favoriteImgDetailUI, Dialog dialog) {
        this.f95144e = favoriteImgDetailUI;
        this.f95143d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95143d.dismiss();
        FavoriteImgDetailUI favoriteImgDetailUI = this.f95144e;
        com.tencent.mm.ui.widget.snackbar.j.b(favoriteImgDetailUI.getString(R.string.c9u), null, favoriteImgDetailUI, null, null);
    }
}
