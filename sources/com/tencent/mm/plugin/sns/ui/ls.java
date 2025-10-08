package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ls implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159870d;

    public ls(SnsTimeLineUI snsTimeLineUI) {
        this.f159870d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$73");
        SnsTimeLineUI snsTimeLineUI = this.f159870d;
        if (SnsTimeLineUI.M6(snsTimeLineUI) != null) {
            SnsTimeLineUI.M6(snsTimeLineUI).a2("");
        }
        SnsMethodCalculate.markStartTimeMs("access$7102", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.f157704q2 = false;
        SnsMethodCalculate.markEndTimeMs("access$7102", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$73");
    }
}
