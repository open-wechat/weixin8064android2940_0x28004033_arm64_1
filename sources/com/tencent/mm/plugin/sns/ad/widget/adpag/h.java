package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdPAGFrameContainer f153572d;

    public h(AdPAGFrameContainer adPAGFrameContainer) {
        this.f153572d = adPAGFrameContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$5");
        int i16 = AdPAGFrameContainer.f153550p;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        MMPAGView mMPAGView = this.f153572d.f153551d;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer");
        mMPAGView.n();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGFrameContainer$5");
    }
}
