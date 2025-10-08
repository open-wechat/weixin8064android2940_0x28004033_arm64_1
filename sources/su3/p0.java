package su3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMPAGView f359126d;

    public p0(MMPAGView mMPAGView) {
        this.f359126d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$pagPlaying$1$1");
        MMPAGView mMPAGView = this.f359126d;
        try {
            m2.j("SlideFullCardBreakFrameUICtrl", "post pagPlaying", null);
            mMPAGView.g();
        } catch (Throwable th6) {
            pw3.p.c("SlideFullCardBreakFrameUICtrl_pagViewPlay", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$pagPlaying$1$1");
    }
}
