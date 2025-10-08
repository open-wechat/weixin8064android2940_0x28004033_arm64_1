package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes10.dex */
public class oi implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f160140d;

    /* renamed from: e */
    public final /* synthetic */ pi f160141e;

    public oi(pi piVar, int i16) {
        this.f160141e = piVar;
        this.f160140d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2$1");
        SnsLabelUI.R6(this.f160141e.f160195a).d(this.f160140d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLabelUI$2$1");
    }
}
