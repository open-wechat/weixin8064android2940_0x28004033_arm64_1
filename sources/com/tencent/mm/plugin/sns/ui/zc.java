package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes14.dex */
public class zc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f161808d;

    /* renamed from: e */
    public final /* synthetic */ int f161809e;

    /* renamed from: f */
    public final /* synthetic */ ad f161810f;

    public zc(ad adVar, int i16, int i17) {
        this.f161810f = adVar;
        this.f161808d = i16;
        this.f161809e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4$1");
        StringBuilder sb6 = new StringBuilder("play time ");
        int i16 = this.f161808d;
        sb6.append(i16);
        sb6.append(" video time ");
        int i17 = this.f161809e;
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsAdNativieLandingTestUI", sb6.toString(), null);
        ad adVar = this.f161810f;
        if (i17 > 0) {
            SnsAdNativeLandingTestUI snsAdNativeLandingTestUI = adVar.f158009d;
            int i18 = SnsAdNativeLandingTestUI.f157025i;
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            snsAdNativeLandingTestUI.getClass();
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            SnsAdNativeLandingTestUI snsAdNativeLandingTestUI2 = adVar.f158009d;
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
            snsAdNativeLandingTestUI2.getClass();
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI");
        }
        if (adVar.f158009d.f157027f.getVideoTotalTime() != i17) {
            adVar.f158009d.f157027f.setVideoTotalTime(i17);
        }
        adVar.f158009d.f157027f.a(i16);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$4$1");
    }
}
