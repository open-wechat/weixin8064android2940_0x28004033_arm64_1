package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import s65.u1;

/* loaded from: classes4.dex */
public class d implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AdPAGFrameContainer f153568a;

    public d(AdPAGFrameContainer adPAGFrameContainer) {
        this.f153568a = adPAGFrameContainer;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$1");
        AdPAGFrameContainer adPAGFrameContainer = this.f153568a;
        if (AdPAGFrameContainer.a(adPAGFrameContainer) != null && AdPAGFrameContainer.a(adPAGFrameContainer).getVisibility() == 0) {
            m2.j("AdPAGFrameContainer", "mThumbIv need to be gone", null);
            AdPAGFrameContainer.a(adPAGFrameContainer).clearAnimation();
            AdPAGFrameContainer.a(adPAGFrameContainer).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$1");
    }
}
