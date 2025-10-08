package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public class l6 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f159716d;

    public l6(i6 i6Var) {
        this.f159716d = i6Var;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.NewSightWidget$12");
        th5.m mVar = th5.m.f364638d;
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.NewSightWidget$12");
        return mVar;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.NewSightWidget$12");
        this.f159716d.a(obj);
        SnsMethodCalculate.markEndTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.NewSightWidget$12");
    }
}
