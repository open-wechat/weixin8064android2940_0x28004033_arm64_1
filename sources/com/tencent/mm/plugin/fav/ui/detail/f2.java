package com.tencent.mm.plugin.fav.ui.detail;

import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class f2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ FavoriteVideoPlayUI f95128d;

    public f2(FavoriteVideoPlayUI favoriteVideoPlayUI) {
        this.f95128d = favoriteVideoPlayUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        FavoriteVideoPlayUI favoriteVideoPlayUI = this.f95128d;
        favoriteVideoPlayUI.f95079p.getViewTreeObserver().removeOnPreDrawListener(this);
        favoriteVideoPlayUI.f95087x.c(favoriteVideoPlayUI.f95079p, favoriteVideoPlayUI.f95078o, new e2(this));
        return true;
    }
}
