package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f161452d;

    public z0(a1 a1Var) {
        this.f161452d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1$1");
        SnsAdTouchProgressView snsAdTouchProgressView = this.f161452d.f161073d;
        b1 b1Var = snsAdTouchProgressView.f160999n;
        if (b1Var != null) {
            snsAdTouchProgressView.f160994f = true;
            b1Var.onFinish();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTouchProgressView$1$1");
    }
}
