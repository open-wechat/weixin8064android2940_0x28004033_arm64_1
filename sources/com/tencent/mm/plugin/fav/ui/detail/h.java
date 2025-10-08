package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class h implements r3 {

    /* renamed from: d */
    public final /* synthetic */ FavoriteFileDetailUI f95135d;

    public h(FavoriteFileDetailUI favoriteFileDetailUI) {
        this.f95135d = favoriteFileDetailUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95135d;
        favoriteFileDetailUI.A.stop();
        if (favoriteFileDetailUI.f95024J) {
            return;
        }
        favoriteFileDetailUI.f95024J = true;
        x3.h(new g(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        eo.k.b();
        FavoriteFileDetailUI favoriteFileDetailUI = this.f95135d;
        favoriteFileDetailUI.A.setLoop(true);
        favoriteFileDetailUI.A.start();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
