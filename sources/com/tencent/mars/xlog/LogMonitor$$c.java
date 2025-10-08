package com.tencent.mars.xlog;

import com.tencent.mars.xlog.WindowCounter;

/* loaded from: classes11.dex */
public final /* synthetic */ class LogMonitor$$c implements WindowCounter.TriggeredCallBack {
    @Override // com.tencent.mars.xlog.WindowCounter.TriggeredCallBack
    public final void onThresholdTriggered(String str, String str2, long j16) {
        LogMonitor.lambda$new$2(str, str2, j16);
    }
}
