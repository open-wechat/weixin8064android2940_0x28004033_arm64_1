package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.mmdata.rpt.SnsErrorCommonReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l3 f154527d;

    /* renamed from: e */
    public final /* synthetic */ String f154528e;

    /* renamed from: f */
    public final /* synthetic */ String f154529f;

    public i3(j3 j3Var, l3 l3Var, String str, String str2) {
        this.f154527d = l3Var;
        this.f154528e = str;
        this.f154529f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1$1");
        i4 i4VarHb = l4.Hb();
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        l3 l3Var = this.f154527d;
        int i16 = l3Var.f154631m;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        i4VarHb.u(i16, l3Var.hashCode());
        rg0.j1.i();
        rg0.j1.n().f345592b.g(l3Var);
        SnsErrorCommonReportStruct snsErrorCommonReportStruct = new SnsErrorCommonReportStruct();
        snsErrorCommonReportStruct.f57622d = 1;
        snsErrorCommonReportStruct.f57623e = snsErrorCommonReportStruct.b("StringParam1", this.f154528e, true);
        snsErrorCommonReportStruct.f57624f = snsErrorCommonReportStruct.b("StringParam2", this.f154529f, true);
        snsErrorCommonReportStruct.k();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1$1");
    }
}
