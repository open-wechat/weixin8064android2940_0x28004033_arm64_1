package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaskImageView f160539d;

    public s5(MaskImageView maskImageView) {
        this.f160539d = maskImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.MaskImageView$1");
        MaskImageView maskImageView = this.f160539d;
        maskImageView.setPressed(false);
        maskImageView.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.MaskImageView$1");
    }
}
