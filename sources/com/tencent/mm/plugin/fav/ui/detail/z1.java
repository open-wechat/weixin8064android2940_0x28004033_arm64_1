package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.R;
import com.tencent.mm.vfs.w6;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public class z1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavoriteVideoPlayUI f95227d;

    public z1(FavoriteVideoPlayUI favoriteVideoPlayUI) {
        this.f95227d = favoriteVideoPlayUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        FavoriteVideoPlayUI favoriteVideoPlayUI = this.f95227d;
        if (favoriteVideoPlayUI.f95086w) {
            if (w6.k(favoriteVideoPlayUI.f95072f)) {
                g4Var.add(0, 1, 0, favoriteVideoPlayUI.getString(R.string.ccw));
            }
            g4Var.add(0, 2, 0, favoriteVideoPlayUI.getString(R.string.i8d));
        }
    }
}
