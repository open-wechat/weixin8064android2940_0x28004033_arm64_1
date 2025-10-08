package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class we implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xe f160909d;

    public we(xe xeVar) {
        this.f160909d = xeVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5$2");
        xe xeVar = this.f160909d;
        xeVar.f161645f.finish();
        xeVar.f161645f.overridePendingTransition(0, 0);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$5$2");
    }
}
