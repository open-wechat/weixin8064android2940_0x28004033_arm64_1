package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public float f157989d;

    /* renamed from: e, reason: collision with root package name */
    public float f157990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlipView f157991f;

    public a3(FlipView flipView) {
        this.f157991f = flipView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$ClickRunnable");
        this.f157991f.i(this.f157989d, this.f157990e);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.FlipView$ClickRunnable");
    }
}
