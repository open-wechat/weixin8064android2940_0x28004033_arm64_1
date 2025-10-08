package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class u1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w1 f159101d;

    public u1(w1 w1Var) {
        this.f159101d = w1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$onBeforeFinish$1");
        m2.j("MicroMsg.OldVersionUIC", "exec checkLeakFutureEx", null);
        SnsMethodCalculate.markStartTimeMs("access$releaseBaseAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1 w1Var = this.f159101d;
        w1Var.D3();
        SnsMethodCalculate.markEndTimeMs("access$releaseBaseAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markStartTimeMs("access$releaseBase", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.C3();
        SnsMethodCalculate.markEndTimeMs("access$releaseBase", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markStartTimeMs("access$releaseADAbout", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        w1Var.B3();
        SnsMethodCalculate.markEndTimeMs("access$releaseADAbout", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.OldVersionUIC$onBeforeFinish$1");
    }
}
