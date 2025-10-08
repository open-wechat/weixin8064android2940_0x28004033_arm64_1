package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f154615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.h7 f154616e;

    public l(AdLandingPagesProxy adLandingPagesProxy, com.tencent.mm.storage.d3 d3Var, com.tencent.mm.storage.h7 h7Var) {
        this.f154615d = d3Var;
        this.f154616e = h7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.d3 d3Var = this.f154615d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$8");
        try {
            if (((int) d3Var.f61774x2) == 0) {
                ((com.tencent.mm.storage.o3) this.f154616e).i0(d3Var);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", th6.toString(), null);
        }
        if (((int) d3Var.f61774x2) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "addContact : insert contact failed", null);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$8");
        } else {
            nt0.b2.k0(d3Var);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$8");
        }
    }
}
