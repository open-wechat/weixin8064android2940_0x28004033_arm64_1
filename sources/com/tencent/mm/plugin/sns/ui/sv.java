package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SnsActivityPostActionReportStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class sv implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv f160626d;

    public sv(rv rvVar) {
        this.f160626d = rvVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener$1");
        rv rvVar = this.f160626d;
        g4Var.p(0, rvVar.f160487k.getString(R.string.f46378u4), rvVar.f160487k.getContext().getString(R.string.f46383u9), 0);
        g4Var.f(1, rvVar.f160487k.getString(R.string.f46386uc));
        if (kx3.g.v()) {
            g4Var.v(kx3.g.k(rvVar.f160487k.getContext()));
            SnsMethodCalculate.markStartTimeMs("markExposeActivityPostEntrance", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            SnsActivityPostActionReportStruct snsActivityPostActionReportStruct = new SnsActivityPostActionReportStruct();
            snsActivityPostActionReportStruct.f57515d = 4;
            snsActivityPostActionReportStruct.k();
            SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
            SnsMethodCalculate.markEndTimeMs("markExposeActivityPostEntrance", "com.tencent.mm.plugin.sns.spring.SnsActivityPostAction31314Reporter");
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.SnsUserUI$SnsEventListener$1");
    }
}
