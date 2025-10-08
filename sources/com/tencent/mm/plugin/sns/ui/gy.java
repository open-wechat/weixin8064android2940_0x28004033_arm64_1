package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class gy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hy f158660d;

    public gy(hy hyVar) {
        this.f158660d = hyVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation$3");
        hy hyVar = this.f158660d;
        int i16 = hyVar.f158728c;
        int i17 = hyVar.f158726a;
        hy.a(hyVar).getBottom();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.TimeLineScrollAnimation$3");
    }
}
