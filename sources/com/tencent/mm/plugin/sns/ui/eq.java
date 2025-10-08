package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class eq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fq f158488d;

    public eq(fq fqVar) {
        this.f158488d = fqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$22$1");
        fq fqVar = this.f158488d;
        if (SnsTimeLineUI.M6(fqVar.f158587d) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "mAdPullEndFunction called", null);
            SnsTimeLineUI.M6(fqVar.f158587d).a2("");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$22$1");
    }
}
