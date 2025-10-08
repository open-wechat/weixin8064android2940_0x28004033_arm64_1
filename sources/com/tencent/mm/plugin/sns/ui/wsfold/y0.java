package com.tencent.mm.plugin.sns.ui.wsfold;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f161597a;

    public y0(e1 e1Var) {
        this.f161597a = e1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$onCreate$2");
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
            v vVarI3 = this.f161597a.I3();
            SnsMethodCalculate.markEndTimeMs("access$getDataUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
            vVarI3.getClass();
            SnsMethodCalculate.markStartTimeMs("markLoadingShowTime", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
            qb3.f fVar = vVarI3.G3().f143231d;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("setLoadingShowTimeMs", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
            ((l0) fVar).f161542d = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("setLoadingShowTimeMs", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
            SnsMethodCalculate.markEndTimeMs("markLoadingShowTime", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$onCreate$2");
    }
}
