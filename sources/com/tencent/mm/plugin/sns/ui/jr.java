package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class jr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159604d;

    public jr(SnsTimeLineUI snsTimeLineUI) {
        this.f159604d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$47");
        StringBuilder sb6 = new StringBuilder("onResume go to playAnim ");
        Boolean bool = SnsTimeLineUI.f157678r2;
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsTimeLineUI snsTimeLineUI = this.f159604d;
        boolean z16 = snsTimeLineUI.E;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z17 = snsTimeLineUI.E;
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (z17) {
            SnsMethodCalculate.markStartTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            snsTimeLineUI.E = false;
            SnsMethodCalculate.markEndTimeMs("access$1402", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsTimeLineUI.P6(snsTimeLineUI).c();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$47");
    }
}
