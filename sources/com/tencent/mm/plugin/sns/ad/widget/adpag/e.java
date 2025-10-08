package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes4.dex */
public class e implements v1 {

    /* renamed from: d */
    public final /* synthetic */ AdPAGFrameContainer f153569d;

    public e(AdPAGFrameContainer adPAGFrameContainer) {
        this.f153569d = adPAGFrameContainer;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
        int i16 = AdPAGFrameContainer.f153550p;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        AdPAGFrameContainer adPAGFrameContainer = this.f153569d;
        adPAGFrameContainer.getClass();
        SnsMethodCalculate.markStartTimeMs("startListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        MMPAGView mMPAGView2 = adPAGFrameContainer.f153551d;
        if (mMPAGView2 == null) {
            SnsMethodCalculate.markEndTimeMs("startListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        } else {
            try {
                if (!adPAGFrameContainer.f153555h) {
                    adPAGFrameContainer.f153555h = true;
                    mMPAGView2.b(adPAGFrameContainer.f153557m);
                    m2.j("AdPAGFrameContainer", "startListenFlushListener", null);
                }
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("startListenFlushListener", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        }
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$2");
    }
}
