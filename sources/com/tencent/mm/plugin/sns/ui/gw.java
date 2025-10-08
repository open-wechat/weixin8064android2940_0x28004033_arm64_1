package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class gw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsWsFoldDetailUI f158658d;

    public gw(SnsWsFoldDetailUI snsWsFoldDetailUI) {
        this.f158658d = snsWsFoldDetailUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$6");
        this.f158658d.d1();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI$6");
    }
}
