package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes14.dex */
public class xc implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingTestUI f161638d;

    public xc(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f161638d = snsAdNativeLandingTestUI;
    }

    @Override // oq3.e
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$2");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsAdNativieLandingTestUI", "onSeek time " + i16, null);
        double d16 = (double) i16;
        int i17 = SnsAdNativeLandingTestUI.f157025i;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = this.f161638d;
        snsAdNativeLandingTestUI.f157028g = d16;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        SnsAdNativeLandingTestUI.K6(snsAdNativeLandingTestUI).f(d16);
        SnsMethodCalculate.markEndTimeMs("onSeekTo", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$2");
    }

    @Override // oq3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$2");
        SnsMethodCalculate.markEndTimeMs("onSeekPre", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$2");
    }

    @Override // oq3.e
    public void d(int i16) {
        SnsMethodCalculate.markStartTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$2");
        SnsMethodCalculate.markEndTimeMs("onSeeking", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$2");
    }
}
