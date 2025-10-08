package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class pk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f160225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk f160226e;

    public pk(qk qkVar, int i16) {
        this.f160226e = qkVar;
        this.f160225d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance$1");
        try {
            this.f160226e.E.setMMTitle(this.f160225d);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUIWithRelevance", "setMMTitle error: " + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$SnsMsgAdapterWithRelevance$1");
    }
}
