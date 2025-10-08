package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import y45.l3;

/* loaded from: classes3.dex */
public class w1 implements l3 {

    /* renamed from: a */
    public final /* synthetic */ FavoriteVideoPlayUI f95207a;

    public w1(FavoriteVideoPlayUI favoriteVideoPlayUI) {
        this.f95207a = favoriteVideoPlayUI;
    }

    @Override // y45.l3
    public void a() {
        FavoriteVideoPlayUI favoriteVideoPlayUI = this.f95207a;
        if (favoriteVideoPlayUI.f95089z) {
            if (!favoriteVideoPlayUI.f95079p.f95897w) {
                m2.j("MicroMsg.FavoriteVideoPlayUI", "longClickListener onClick isPrepared:false", null);
                return;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) favoriteVideoPlayUI.getContext(), 1, false);
            i1Var.f198461i = new z1(favoriteVideoPlayUI);
            i1Var.f198469q = new a2(favoriteVideoPlayUI);
            i1Var.u();
        }
    }
}
