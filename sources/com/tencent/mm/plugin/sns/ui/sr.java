package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class sr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160602d;

    public sr(SnsTimeLineUI snsTimeLineUI) {
        this.f160602d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$54");
        SnsTimeLineUI snsTimeLineUI = this.f160602d;
        if (SnsTimeLineUI.O6(snsTimeLineUI) == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$54");
            return;
        }
        SnsTimeLineUI.O6(snsTimeLineUI).f159699n.f158729d = SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getBottom();
        SnsTimeLineUI.O6(snsTimeLineUI).f159699n.f158730e = SnsTimeLineUI.e7(snsTimeLineUI).f157758e.getTop();
        SnsTimeLineUI.P6(snsTimeLineUI).f160614r = com.tencent.mm.ui.lk.a(snsTimeLineUI.getContext(), -44);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$54");
    }
}
