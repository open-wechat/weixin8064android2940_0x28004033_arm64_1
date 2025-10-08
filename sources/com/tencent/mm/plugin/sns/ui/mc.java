package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nc f159919d;

    public mc(nc ncVar) {
        this.f159919d = ncVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$5$1$1");
        this.f159919d.f160022e.f160133a.T7();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$5$1$1");
    }
}
