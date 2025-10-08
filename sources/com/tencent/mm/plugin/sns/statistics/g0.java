package com.tencent.mm.plugin.sns.statistics;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import rd5.t0;

/* loaded from: classes4.dex */
public class g0 implements jy1.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f155093a;

    public g0(l0 l0Var) {
        this.f155093a = l0Var;
    }

    @Override // jy1.e
    public void a(Object obj, px1.h hVar, View view) {
        SnsMethodCalculate.markStartTimeMs("onDisappear", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$3");
        SnsMethodCalculate.markEndTimeMs("onDisappear", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$3");
    }

    @Override // jy1.e
    public void b(Object obj, px1.h hVar, View view) {
        SnsMethodCalculate.markStartTimeMs("onAppear", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$3");
        ((t0) t0.f344539d).q(new f0(this, hVar), "sns_feed_expose_tag");
        SnsMethodCalculate.markEndTimeMs("onAppear", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper$3");
    }
}
