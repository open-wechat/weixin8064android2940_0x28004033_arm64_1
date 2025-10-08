package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f154423d;

    public g7(n7 n7Var) {
        this.f154423d = n7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$3");
        synchronized (n7.b(this.f154423d)) {
            while (n7.b(this.f154423d).size() > 0) {
                try {
                    ((aw0.t0) n7.b(this.f154423d).poll()).e();
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$3");
                    throw th6;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsVideoService$3");
    }
}
