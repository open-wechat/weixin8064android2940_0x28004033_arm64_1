package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z0 f161712d;

    public y0(z0 z0Var) {
        this.f161712d = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1$2$1");
        l1 l1Var = this.f161712d.f161766g.Y;
        List list = l1.B;
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        l1Var.f159691f = false;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1$2$1");
    }
}
