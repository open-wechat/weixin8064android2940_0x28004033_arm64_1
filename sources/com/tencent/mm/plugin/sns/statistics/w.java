package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.kc;

/* loaded from: classes4.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final w f155256d = new w();

    public w() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$doReport$1");
        jx3.o snsPostCgiReportObj = (jx3.o) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$doReport$1");
        kotlin.jvm.internal.o.g(snsPostCgiReportObj, "snsPostCgiReportObj");
        lp1.f fVar = lp1.g.f299044a;
        fVar.i("SnsPublishProcess", "cgiReconnectCnt", Integer.valueOf(snsPostCgiReportObj.f284549e));
        if (!x8.K0(snsPostCgiReportObj.f284550f)) {
            String cgiresult = snsPostCgiReportObj.f284550f;
            kotlin.jvm.internal.o.f(cgiresult, "cgiresult");
            fVar.i("SnsPublishProcess", "cgiresult", cgiresult);
        }
        fVar.i("SnsPublishProcess", "returnDuration", Integer.valueOf((int) (kc.c() - snsPostCgiReportObj.f284551g)));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$doReport$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$doReport$1");
        return f0Var;
    }
}
