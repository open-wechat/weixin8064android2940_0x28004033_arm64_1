package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUIWithAll f159928d;

    public mk(SnsMsgUIWithAll snsMsgUIWithAll) {
        this.f159928d = snsMsgUIWithAll;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithAll$3");
        try {
            this.f159928d.j7();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUIWithAll", "onActivityResult error: " + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithAll$3");
    }
}
