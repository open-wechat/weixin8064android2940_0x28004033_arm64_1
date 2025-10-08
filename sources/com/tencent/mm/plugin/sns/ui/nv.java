package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.mmdata.rpt.SnsUserBehaviourInfoStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nv implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f160052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f160053e;

    public nv(SnsUserUI snsUserUI, String str) {
        this.f160053e = snsUserUI;
        this.f160052d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$6");
        int i16 = SnsUserUI.U;
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsUserUI snsUserUI = this.f160053e;
        snsUserUI.getClass();
        SnsMethodCalculate.markStartTimeMs("setupRptInfo", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStructB = l0Var.B();
        snsUserBehaviourInfoStructB.f57850d = snsUserBehaviourInfoStructB.b("OwnerUsername", snsUserUI.f157874i, true);
        if (snsUserUI.f157876n) {
            l0Var.B().f57852f = 1L;
        } else {
            l0Var.B().f57852f = 0L;
        }
        l0Var.B().f57851e = snsUserUI.f157879q;
        SnsUserBehaviourInfoStruct snsUserBehaviourInfoStructB2 = l0Var.B();
        com.tencent.mm.plugin.sns.storage.z1 z1VarHc = com.tencent.mm.plugin.sns.model.l4.hc();
        String str = snsUserUI.f157874i;
        z1VarHc.getClass();
        SnsMethodCalculate.markStartTimeMs("isBgExist", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
        com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = z1VarHc.R0(str);
        if (y1VarR0.field_snsBgId == 0 && (com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_bgId) || y1VarR0.field_bgId.equals("0"))) {
            SnsMethodCalculate.markEndTimeMs("isBgExist", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            z16 = false;
        } else {
            SnsMethodCalculate.markEndTimeMs("isBgExist", "com.tencent.mm.plugin.sns.storage.SnsExtStorage");
            z16 = true;
        }
        snsUserBehaviourInfoStructB2.f57867u = z16 ? 1L : 0L;
        l0Var.B().f57868v = com.tencent.mm.sdk.platformtools.x8.K0(this.f160052d) ? 0L : 1L;
        SnsMethodCalculate.markEndTimeMs("setupRptInfo", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsUserUI$6");
    }
}
