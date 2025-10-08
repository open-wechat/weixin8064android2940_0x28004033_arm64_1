package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class xa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ya f161636d;

    public xa(ya yaVar) {
        this.f161636d = yaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$5$1");
        this.f161636d.f161736d.finish();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI$5$1");
    }
}
