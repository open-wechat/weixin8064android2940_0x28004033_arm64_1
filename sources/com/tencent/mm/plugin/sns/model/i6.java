package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.events.SnsRetryEditTipExpiredEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f154539d;

    public i6(k6 k6Var) {
        this.f154539d = k6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsRetryEditTipManager", "run resetTask", null);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        k6 k6Var = this.f154539d;
        k6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("removeDraftTmpFile", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        l4.xd().post(new j6(k6Var, k6Var.f154601b));
        SnsMethodCalculate.markEndTimeMs("removeDraftTmpFile", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        k6Var.e();
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markStartTimeMs("notifyDataChanged", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        new SnsRetryEditTipExpiredEvent().e();
        SnsMethodCalculate.markEndTimeMs("notifyDataChanged", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        k6Var.f154602c = null;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        k6Var.f154603d = "";
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsRetryEditTipManager$1");
    }
}
