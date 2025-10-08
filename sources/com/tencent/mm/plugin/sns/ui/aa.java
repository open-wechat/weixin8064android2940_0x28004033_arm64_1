package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class aa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.d3 f158005d;

    /* renamed from: e */
    public final /* synthetic */ ba f158006e;

    public aa(ba baVar, com.tencent.mm.storage.d3 d3Var) {
        this.f158006e = baVar;
        this.f158005d = d3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$8$1");
        ba baVar = this.f158006e;
        com.tencent.mm.storage.d3 d3Var = this.f158005d;
        if (d3Var == null || !d3Var.u2()) {
            oa.i(baVar.f158143d).setText(oa.k(baVar.f158143d).btnTitle);
        } else {
            oa.i(baVar.f158143d).setText(oa.k(baVar.f158143d).clickActionInfo.Q);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$8$1");
    }
}
