package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public class gt implements Continuation {
    public gt(SnsUIAction snsUIAction) {
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUIAction$11");
        th5.m mVar = th5.m.f364638d;
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsUIAction$11");
        return mVar;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.SnsUIAction$11");
        SnsMethodCalculate.markEndTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.SnsUIAction$11");
    }
}
