package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f159133d;

    /* renamed from: e */
    public final /* synthetic */ w1 f159134e;

    public v1(View view, w1 w1Var) {
        this.f159133d = view;
        this.f159134e = w1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$onCreate$$inlined$doOnPreDraw$1");
        SnsMethodCalculate.markStartTimeMs("access$getSnsAdStatistic$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        mt3.a1 a1Var = this.f159134e.f159140d;
        SnsMethodCalculate.markEndTimeMs("access$getSnsAdStatistic$p", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        a1Var.e();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$onCreate$$inlined$doOnPreDraw$1");
    }
}
