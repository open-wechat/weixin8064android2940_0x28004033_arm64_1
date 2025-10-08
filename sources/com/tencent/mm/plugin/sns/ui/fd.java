package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes14.dex */
public class fd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAdNativeLandingTestUI f158565d;

    public fd(SnsAdNativeLandingTestUI snsAdNativeLandingTestUI) {
        this.f158565d = snsAdNativeLandingTestUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$9");
        this.f158565d.f157027f.setIsPlay(true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$9");
    }
}
