package su3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f359094d;

    public e0(MMPAGView mMPAGView) {
        this.f359094d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$bindCurrentProductViewDataAndDoAnimation$1$1");
        try {
            this.f359094d.n();
        } catch (Throwable th6) {
            pw3.p.c("SlideFullCardBreakFrameUICtrlbindCurrentProductViewDataAndDoAnimation_pagViewStop", th6);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$bindCurrentProductViewDataAndDoAnimation$1$1");
    }
}
