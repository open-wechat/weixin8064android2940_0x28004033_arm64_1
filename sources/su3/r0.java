package su3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMPAGView f359130d;

    public r0(MMPAGView mMPAGView) {
        this.f359130d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$reset$1");
        MMPAGView mMPAGView = this.f359130d;
        try {
            mMPAGView.n();
            ((rd5.t0) rd5.t0.f344539d).g(new q0(mMPAGView));
        } catch (Throwable th6) {
            pw3.p.c("SlideFullCardBreakFrameUICtrlreset_pagViewStop", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$reset$1");
    }
}
