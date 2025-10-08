package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public class t7 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o7 f160638d;

    public t7(o7 o7Var) {
        this.f160638d = o7Var;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.PicWidget$5");
        th5.m mVar = th5.m.f364638d;
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.PicWidget$5");
        return mVar;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.PicWidget$5");
        this.f160638d.a(obj);
        SnsMethodCalculate.markEndTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.PicWidget$5");
    }
}
