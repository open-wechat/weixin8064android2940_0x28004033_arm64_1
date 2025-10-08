package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class pj implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ SnsMsgUI f160224d;

    public pj(SnsMsgUI snsMsgUI) {
        this.f160224d = snsMsgUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$17");
        com.tencent.mm.plugin.sns.model.l4.sd().post(new oj(this));
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$17");
    }
}
