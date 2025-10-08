package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class q extends th5.a implements kotlinx.coroutines.q0 {
    public q(kotlinx.coroutines.p0 p0Var) {
        super(p0Var);
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$$inlined$CoroutineExceptionHandler$1");
        com.tencent.mm.sdk.platformtools.m2.e("SnsAdCoverVideoView", "the exception is " + th6.getMessage(), null);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$hideThumbViewWhenFirstFrameRender$$inlined$CoroutineExceptionHandler$1");
    }
}
