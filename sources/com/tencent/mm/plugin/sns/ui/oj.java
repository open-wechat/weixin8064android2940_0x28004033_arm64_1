package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class oj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pj f160142d;

    public oj(pj pjVar) {
        this.f160142d = pjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$17$1");
        synchronized (SnsMsgUI.K6(this.f160142d.f160224d)) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "comment notify", null);
                SnsMsgUI snsMsgUI = this.f160142d.f160224d;
                SnsMethodCalculate.markStartTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                snsMsgUI.f157503q = true;
                SnsMethodCalculate.markEndTimeMs("access$1802", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                SnsMsgUI.K6(this.f160142d.f160224d).onNotifyChange(null, null);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$17$1");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$17$1");
    }
}
