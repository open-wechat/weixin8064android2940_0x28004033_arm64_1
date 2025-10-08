package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LongVideoFullScreenView f159715d;

    public l5(LongVideoFullScreenView longVideoFullScreenView) {
        this.f159715d = longVideoFullScreenView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$5");
        LongVideoFullScreenView.a(this.f159715d, false);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.LongVideoFullScreenView$5");
    }
}
