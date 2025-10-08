package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;

/* loaded from: classes14.dex */
public class ed implements kd {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingTestUI f158473a;

    public ed(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f158473a = snsAdNativeLandingTestUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.kd
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onFail", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SnsAdNativieLandingTestUI", str, null);
        SnsMethodCalculate.markEndTimeMs("onFail", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
    }

    @Override // com.tencent.mm.plugin.sns.ui.kd
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f158473a;
        SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).setVideoPath(str);
        SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).setLoop(true);
        if (snsAdNativeLandingTestUI.f157027f.getIsPlay()) {
            VideoSightView videoSightViewK6 = SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            double d16 = snsAdNativeLandingTestUI.f157028g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            videoSightViewK6.f(d16);
            SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).start();
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
    }

    @Override // com.tencent.mm.plugin.sns.ui.kd
    public void c(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f158473a;
        if (SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).isPlaying()) {
            SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
            return;
        }
        SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).setLoop(false);
        if (!str.equals(SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).getVideoPath())) {
            SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).setVideoPath(str);
        }
        if (snsAdNativeLandingTestUI.f157027f.getIsPlay()) {
            VideoSightView videoSightViewK6 = SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            double d16 = snsAdNativeLandingTestUI.f157028g;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            videoSightViewK6.f(d16);
            SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).start();
        }
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$8");
    }
}
