package com.tencent.mm.plugin.finder.live.widget;

import android.os.Message;

/* loaded from: classes9.dex */
public final class cm implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveLoopBannerView f111451d;

    /* renamed from: e */
    public final /* synthetic */ Message f111452e;

    public cm(FinderLiveLoopBannerView finderLiveLoopBannerView, Message message) {
        this.f111451d = finderLiveLoopBannerView;
        this.f111452e = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveLoopBannerView finderLiveLoopBannerView = this.f111451d;
        finderLiveLoopBannerView.f111157n.sendMessageDelayed(this.f111452e, finderLiveLoopBannerView.getLoopDuration());
    }
}
