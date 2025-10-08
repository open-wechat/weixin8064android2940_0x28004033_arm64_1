package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f155259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f155260e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i16, int i17) {
        super(1);
        this.f155259d = i16;
        this.f155260e = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$reportNetPost$1");
        jx3.o snsPostCgiReportObj = (jx3.o) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$reportNetPost$1");
        kotlin.jvm.internal.o.g(snsPostCgiReportObj, "snsPostCgiReportObj");
        String str = snsPostCgiReportObj.f284550f;
        String strValueOf = String.valueOf(this.f155259d);
        if (!x8.K0(str)) {
            strValueOf = str + "#" + strValueOf;
        }
        snsPostCgiReportObj.f284550f = strValueOf;
        snsPostCgiReportObj.f284549e++;
        b0 b0Var = c0.f155083a;
        b0Var.o(snsPostCgiReportObj);
        lp1.g.f299044a.j("SnsPublishProcess", "opresult_", 6, jp1.u.f281696d);
        b0Var.d(this.f155260e + "");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$reportNetPost$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$reportNetPost$1");
        return f0Var;
    }
}
