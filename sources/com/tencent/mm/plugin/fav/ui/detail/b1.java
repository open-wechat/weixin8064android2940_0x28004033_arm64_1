package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class b1 implements r3 {

    /* renamed from: d */
    public final /* synthetic */ FavoriteSightDetailUI f95101d;

    public b1(FavoriteSightDetailUI favoriteSightDetailUI) {
        this.f95101d = favoriteSightDetailUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        this.f95101d.f95055q.f(0.0d);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        m2.e("MicroMsg.FavoriteSightDetailUI", "VideoPlay: on play video error what %d extra %d.", Integer.valueOf(i16), Integer.valueOf(i17));
        FavoriteSightDetailUI favoriteSightDetailUI = this.f95101d;
        if (i16 == -1) {
            favoriteSightDetailUI.f95055q.stop();
            if (w6.k(vz1.o1.x(favoriteSightDetailUI.f95058t))) {
                favoriteSightDetailUI.P6();
                return;
            } else {
                if (w6.k(vz1.o1.U(favoriteSightDetailUI.f95058t))) {
                    favoriteSightDetailUI.f95056r.setVisibility(0);
                    return;
                }
                return;
            }
        }
        if (favoriteSightDetailUI.f95062x) {
            onCompletion();
            return;
        }
        favoriteSightDetailUI.f95055q.stop();
        if (favoriteSightDetailUI.f95061w) {
            return;
        }
        favoriteSightDetailUI.f95061w = true;
        x3.h(new a1(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        m2.j("MicroMsg.FavoriteSightDetailUI", " onPrepared", null);
        FavoriteSightDetailUI favoriteSightDetailUI = this.f95101d;
        favoriteSightDetailUI.f95055q.setLoop(true);
        favoriteSightDetailUI.f95062x = favoriteSightDetailUI.f95055q.start();
        x3.h(new z0(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
