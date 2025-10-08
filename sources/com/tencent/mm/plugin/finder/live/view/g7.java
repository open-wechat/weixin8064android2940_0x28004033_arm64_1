package com.tencent.mm.plugin.finder.live.view;

/* loaded from: classes3.dex */
public final class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGiftSendBtn f109968d;

    public g7(FinderLiveGiftSendBtn finderLiveGiftSendBtn) {
        this.f109968d = finderLiveGiftSendBtn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveGiftSendBtn finderLiveGiftSendBtn = this.f109968d;
        finderLiveGiftSendBtn.d();
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_gift_send_again", finderLiveGiftSendBtn.f109587f, finderLiveGiftSendBtn.getReportSdkViewInfo(), 25561);
    }
}
