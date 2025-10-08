package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes3.dex */
public class v1 implements i3 {

    /* renamed from: a */
    public final /* synthetic */ FavoriteVideoPlayUI f95203a;

    public v1(FavoriteVideoPlayUI favoriteVideoPlayUI) {
        this.f95203a = favoriteVideoPlayUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        new q3().post(new u1(this));
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
