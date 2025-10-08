package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class jt implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ pw3.p0 f159625d;

    /* renamed from: e */
    public final /* synthetic */ kt f159626e;

    public jt(kt ktVar, pw3.p0 p0Var) {
        this.f159626e = ktVar;
        this.f159625d = p0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$13$1");
        SnsUIAction.d(this.f159626e.f159675d).b(this.f159625d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUIAction$13$1");
    }
}
