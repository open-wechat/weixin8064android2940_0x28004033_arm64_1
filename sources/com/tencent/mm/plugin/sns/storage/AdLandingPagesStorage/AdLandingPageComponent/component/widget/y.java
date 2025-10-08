package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public class y implements m {

    /* renamed from: a */
    public final /* synthetic */ AdlandingVideoSightView f156061a;

    public y(AdlandingVideoSightView adlandingVideoSightView) {
        this.f156061a = adlandingVideoSightView;
    }

    public void a(u uVar, long j16) {
        SnsMethodCalculate.markStartTimeMs("onDecodeProgress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingVideoSightView$2");
        AdlandingVideoSightView adlandingVideoSightView = this.f156061a;
        if (adlandingVideoSightView.S == 0) {
            adlandingVideoSightView.S = adlandingVideoSightView.getDuration();
        }
        if (adlandingVideoSightView.L != null) {
            int i16 = adlandingVideoSightView.S;
            adlandingVideoSightView.L.p((int) j16, adlandingVideoSightView.S);
        }
        SnsMethodCalculate.markEndTimeMs("onDecodeProgress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingVideoSightView$2");
    }
}
