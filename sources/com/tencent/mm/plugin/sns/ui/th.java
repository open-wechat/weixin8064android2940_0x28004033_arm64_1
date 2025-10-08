package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class th implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f160651d;

    public th(SnsInfoFlip snsInfoFlip) {
        this.f160651d = snsInfoFlip;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$3");
        SnsInfoFlip snsInfoFlip = this.f160651d;
        if (SnsInfoFlip.J(snsInfoFlip) != null) {
            SnsInfoFlip.J(snsInfoFlip).o();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$3");
    }
}
