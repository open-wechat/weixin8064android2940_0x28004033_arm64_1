package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes14.dex */
public class ad implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingTestUI f158009d;

    public ad(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f158009d = snsAdNativeLandingTestUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
        int i18 = SnsAdNativeLandingTestUI.f157025i;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f158009d;
        snsAdNativeLandingTestUI.getClass();
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        snsAdNativeLandingTestUI.getClass();
        SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsMethodCalculate.markEndTimeMs("onGetVideoSize", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        SnsMethodCalculate.markStartTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
        SnsMethodCalculate.markEndTimeMs("onCompletion", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
        SnsAdNativeLandingTestUI.K6(this.f158009d).stop();
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f158009d;
        if (snsAdNativeLandingTestUI.f157027f.getIsPlay()) {
            SnsAdNativeLandingTestUI.L6(snsAdNativeLandingTestUI);
        }
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
        com.tencent.mm.sdk.platformtools.x3.h(new zc(this, i16, i17));
        SnsMethodCalculate.markEndTimeMs("onPlayTime", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4");
        return 0;
    }
}
