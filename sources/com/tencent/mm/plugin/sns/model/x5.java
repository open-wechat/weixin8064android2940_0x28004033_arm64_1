package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class x5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d6 f155007d;

    public x5(d6 d6Var) {
        this.f155007d = d6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        d6 d6Var = this.f155007d;
        d6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("delayCleanCache", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (!l4.Fd() && ((HashMap) d6Var.f154371n).isEmpty()) {
            l4.Na().g();
        }
        SnsMethodCalculate.markEndTimeMs("delayCleanCache", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer$1");
    }
}
