package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMainUIC f142511d;

    public n2(MusicMvMainUIC musicMvMainUIC) {
        this.f142511d = musicMvMainUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicMvMainUIC musicMvMainUIC = this.f142511d;
        MusicMvMainUIC.D3(musicMvMainUIC, musicMvMainUIC.f142167o);
        WxRecyclerAdapter wxRecyclerAdapterG3 = musicMvMainUIC.G3();
        int i16 = musicMvMainUIC.f142167o;
        Object obj = MusicMvMainUIC.f142158J;
        wxRecyclerAdapterG3.notifyItemRangeChanged(i16, 1, MusicMvMainUIC.f142158J);
    }
}
