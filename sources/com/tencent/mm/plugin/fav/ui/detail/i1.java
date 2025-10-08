package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;

/* loaded from: classes13.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FavoriteSightDetailUI f95145d;

    public i1(FavoriteSightDetailUI favoriteSightDetailUI) {
        this.f95145d = favoriteSightDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        VideoPlayerTextureView videoPlayerTextureView;
        FavoriteSightDetailUI favoriteSightDetailUI = this.f95145d;
        if (favoriteSightDetailUI.f95057s.P0() && vz1.o1.d0(favoriteSightDetailUI.f95058t) && (videoPlayerTextureView = favoriteSightDetailUI.f95055q) != null && videoPlayerTextureView.isPlaying()) {
            return;
        }
        favoriteSightDetailUI.Q6(true);
    }
}
