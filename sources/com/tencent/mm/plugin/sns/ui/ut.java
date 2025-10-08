package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ut implements Runnable {
    public ut(SnsUIAction snsUIAction) {
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$7");
        ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).sa();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$7");
    }
}
