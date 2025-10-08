package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f160382d;

    public qj(SnsMsgUI snsMsgUI) {
        this.f160382d = snsMsgUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$18");
        if (SnsMsgUI.K6(this.f160382d) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "notifyUI error,because adapter == null", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$18");
            return;
        }
        synchronized (SnsMsgUI.K6(this.f160382d)) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "notifyUI call adapter onNotifyChange", null);
                SnsMsgUI.K6(this.f160382d).onNotifyChange(null, null);
                SnsMsgUI snsMsgUI = this.f160382d;
                SnsMethodCalculate.markStartTimeMs("access$3002", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
                snsMsgUI.f157500n = false;
                SnsMethodCalculate.markEndTimeMs("access$3002", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$18");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$18");
    }
}
