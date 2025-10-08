package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdLandingPageFloatView f161373d;

    public p0(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        this.f161373d = snsAdLandingPageFloatView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$7");
        SnsAdLandingPageFloatView.d(this.f161373d).G();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$7");
    }
}
