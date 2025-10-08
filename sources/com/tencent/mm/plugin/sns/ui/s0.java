package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes12.dex */
public class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AsyncMaskImageView f160534d;

    public s0(AsyncMaskImageView asyncMaskImageView) {
        this.f160534d = asyncMaskImageView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView$1");
        AsyncMaskImageView asyncMaskImageView = this.f160534d;
        asyncMaskImageView.setPressed(false);
        asyncMaskImageView.invalidate();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView$1");
    }
}
