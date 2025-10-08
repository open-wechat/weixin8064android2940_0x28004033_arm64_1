package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class wq implements xk {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f161474a;

    public wq(SnsTimeLineUI snsTimeLineUI) {
        this.f161474a = snsTimeLineUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.xk
    public void G(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onNetWorkChange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$37");
        z04.b bVar = z04.b.f440987a;
        Boolean bool = SnsTimeLineUI.f157678r2;
        SnsMethodCalculate.markStartTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsTimeLineUI snsTimeLineUI = this.f161474a;
        yk ykVar = snsTimeLineUI.f157713x0;
        SnsMethodCalculate.markEndTimeMs("access$4800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean zA = bVar.a(ykVar);
        SnsMethodCalculate.markStartTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        snsTimeLineUI.Z = zA;
        SnsMethodCalculate.markEndTimeMs("access$4702", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("onNetWorkChange", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$37");
    }
}
