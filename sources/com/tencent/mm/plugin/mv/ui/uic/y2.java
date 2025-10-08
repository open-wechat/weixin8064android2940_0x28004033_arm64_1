package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMainUIC f142733d;

    /* renamed from: e */
    public final /* synthetic */ int f142734e;

    public y2(MusicMvMainUIC musicMvMainUIC, int i16) {
        this.f142733d = musicMvMainUIC;
        this.f142734e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicMvMainUIC musicMvMainUIC = this.f142733d;
        com.tencent.mm.sdk.platformtools.m2.j(musicMvMainUIC.f142159d, "post stopScroll", null);
        WxRecyclerView wxRecyclerView = musicMvMainUIC.f142161f;
        if (wxRecyclerView != null) {
            wxRecyclerView.e1();
        }
        WxRecyclerView wxRecyclerView2 = musicMvMainUIC.f142161f;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.post(new x2(musicMvMainUIC, this.f142734e));
        }
    }
}
