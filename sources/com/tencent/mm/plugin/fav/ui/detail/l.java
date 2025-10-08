package com.tencent.mm.plugin.fav.ui.detail;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f95157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavoriteFileDetailUI f95159f;

    public l(FavoriteFileDetailUI favoriteFileDetailUI, float f16, String str) {
        this.f95159f = favoriteFileDetailUI;
        this.f95157d = f16;
        this.f95158e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95159f;
        favoriteFileDetailUI.f95035w.setProgress((int) this.f95157d);
        favoriteFileDetailUI.f95036x.setText(this.f95158e);
    }
}
