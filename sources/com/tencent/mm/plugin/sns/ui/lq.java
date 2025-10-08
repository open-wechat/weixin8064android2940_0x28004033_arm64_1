package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class lq implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f159868a;

    public lq(SnsTimeLineUI snsTimeLineUI) {
        this.f159868a = snsTimeLineUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$28");
        Void r96 = (Void) obj;
        SnsMethodCalculate.markStartTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$28");
        SnsTimeLineUI snsTimeLineUI = this.f159868a;
        fy3.z zVarM6 = SnsTimeLineUI.M6(snsTimeLineUI);
        if (zVarM6 != null) {
            long jH = zVarM6.h(true);
            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            snsTimeLineUI.f157695l1 = jH;
            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            zVarM6.k().p();
            zVarM6.a2("");
        }
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$28");
        SnsMethodCalculate.markEndTimeMs("call", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$28");
        return r96;
    }
}
