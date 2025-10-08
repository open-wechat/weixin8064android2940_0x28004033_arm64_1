package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ny implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TouchImageView f160055d;

    public ny(TouchImageView touchImageView) {
        this.f160055d = touchImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.TouchImageView$1");
        TouchImageView touchImageView = this.f160055d;
        touchImageView.setPressed(false);
        touchImageView.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.TouchImageView$1");
    }
}
