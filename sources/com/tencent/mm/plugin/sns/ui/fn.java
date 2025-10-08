package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fn implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsSightPlayerUI f158584d;

    public fn(SnsSightPlayerUI snsSightPlayerUI) {
        this.f158584d = snsSightPlayerUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$10");
        this.f158584d.finish();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$10");
    }
}
