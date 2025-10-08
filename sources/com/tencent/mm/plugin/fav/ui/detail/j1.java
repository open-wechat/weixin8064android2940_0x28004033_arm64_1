package com.tencent.mm.plugin.fav.ui.detail;

/* loaded from: classes13.dex */
public class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f95150d;

    /* renamed from: e */
    public final /* synthetic */ FavoriteSightDetailUI f95151e;

    public j1(FavoriteSightDetailUI favoriteSightDetailUI, int i16) {
        this.f95151e = favoriteSightDetailUI;
        this.f95150d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95151e.f95054p.setProgress(this.f95150d);
    }
}
