package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class oq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160150d;

    public oq(SnsTimeLineUI snsTimeLineUI) {
        this.f160150d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$30");
        SnsTimeLineUI snsTimeLineUI = this.f160150d;
        if (SnsTimeLineUI.M6(snsTimeLineUI) == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$30");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z16 = snsTimeLineUI.Y1;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (z16) {
            com.tencent.mm.plugin.sns.model.l4.Na().H();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$30");
    }
}
