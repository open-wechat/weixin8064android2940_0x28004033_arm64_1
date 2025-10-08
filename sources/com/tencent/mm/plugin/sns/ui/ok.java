package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ok implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsMsgUIWithRelevance f160143d;

    public ok(SnsMsgUIWithRelevance snsMsgUIWithRelevance) {
        this.f160143d = snsMsgUIWithRelevance;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$2");
        try {
            SnsMsgUIWithRelevance snsMsgUIWithRelevance = this.f160143d;
            snsMsgUIWithRelevance.getClass();
            SnsMethodCalculate.markStartTimeMs("resetCursorForClearMsg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
            snsMsgUIWithRelevance.f157495f.q();
            snsMsgUIWithRelevance.Z = true;
            snsMsgUIWithRelevance.e7();
            snsMsgUIWithRelevance.enableOptionMenu(false);
            SnsMethodCalculate.markEndTimeMs("resetCursorForClearMsg", "com.tencent.mm.plugin.sns.ui.SnsMsgUI");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUIWithRelevance", "onActivityResult error: " + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$2");
    }
}
