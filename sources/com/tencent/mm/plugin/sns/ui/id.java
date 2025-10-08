package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class id implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f158818d;

    /* renamed from: e */
    public final /* synthetic */ jd f158819e;

    public id(jd jdVar, String str) {
        this.f158819e = jdVar;
        this.f158818d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1$3");
        this.f158819e.f159574b.b(this.f158818d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$DowloadTask$1$3");
    }
}
