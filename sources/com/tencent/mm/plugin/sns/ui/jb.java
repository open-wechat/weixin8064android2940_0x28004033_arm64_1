package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class jb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f159567d;

    public jb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f159567d = snsAdNativeLandingPagesUI;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$17");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f159567d;
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$5002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.f156968g2 = true;
        SnsMethodCalculate.markEndTimeMs("access$5002", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI2 = this.f159567d;
        SnsMethodCalculate.markStartTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = snsAdNativeLandingPagesUI2.f156965f2;
        SnsMethodCalculate.markEndTimeMs("access$5100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (!z16) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI3 = this.f159567d;
            SnsMethodCalculate.markStartTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            boolean z17 = snsAdNativeLandingPagesUI3.f156959d2;
            SnsMethodCalculate.markEndTimeMs("access$5200", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (z17) {
                SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI4 = this.f159567d;
                SnsMethodCalculate.markStartTimeMs("access$5300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
                snsAdNativeLandingPagesUI4.c8();
                SnsMethodCalculate.markEndTimeMs("access$5300", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$17");
    }
}
