package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class hn implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ in f158712d;

    public hn(in inVar) {
        this.f158712d = inVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12$1");
        in inVar = this.f158712d;
        inVar.f159331a.finish();
        inVar.f159331a.overridePendingTransition(0, 0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12$1");
    }
}
