package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class h2 extends androidx.recyclerview.widget.e2 {

    /* renamed from: a */
    public final /* synthetic */ MusicMvMainUIC f142342a;

    public h2(MusicMvMainUIC musicMvMainUIC) {
        this.f142342a = musicMvMainUIC;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        WxRecyclerView wxRecyclerView;
        MusicMvMainUIC musicMvMainUIC = this.f142342a;
        String str = musicMvMainUIC.f142159d;
        int i16 = musicMvMainUIC.f142167o;
        musicMvMainUIC.f142162g.size();
        if (musicMvMainUIC.f142162g.size() <= 0 || musicMvMainUIC.f142167o < 0 || (wxRecyclerView = musicMvMainUIC.f142161f) == null) {
            return;
        }
        wxRecyclerView.post(new f2(musicMvMainUIC));
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        int i18;
        WxRecyclerView wxRecyclerView;
        MusicMvMainUIC musicMvMainUIC = this.f142342a;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onItemRangeChanged, lastPos:" + musicMvMainUIC.f142167o + ", positionStart:" + i16 + ", itemCount:" + i17 + ", dataList.size:" + musicMvMainUIC.f142162g.size(), null);
        if (musicMvMainUIC.f142162g.size() <= 0 || (i18 = musicMvMainUIC.f142167o) < 0) {
            return;
        }
        int i19 = i17 + i16;
        boolean z16 = false;
        if (i16 <= i18 && i18 < i19) {
            z16 = true;
        }
        if (!z16 || musicMvMainUIC.f142166n.f143048j || (wxRecyclerView = musicMvMainUIC.f142161f) == null) {
            return;
        }
        wxRecyclerView.post(new g2(musicMvMainUIC));
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        MusicMvMainUIC musicMvMainUIC = this.f142342a;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "onItemRangeChanged, lastPos:" + musicMvMainUIC.f142167o + ", positionStart:" + i16 + ", itemCount:" + i17 + ", dataList.size:" + musicMvMainUIC.f142162g.size() + ", payLoad:" + obj, null);
        Object obj2 = MusicMvMainUIC.f142158J;
        if (kotlin.jvm.internal.o.b(obj, MusicMvMainUIC.f142158J)) {
            return;
        }
        c(i16, i17);
    }
}
