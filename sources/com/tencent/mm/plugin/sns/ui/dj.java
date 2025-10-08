package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class dj implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsLikesTextView f158411d;

    public dj(SnsLikesTextView snsLikesTextView) {
        this.f158411d = snsLikesTextView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$3");
        this.f158411d.a();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$3");
    }
}
