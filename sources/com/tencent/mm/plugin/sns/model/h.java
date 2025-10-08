package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f154428d;

    /* renamed from: e */
    public final /* synthetic */ i f154429e;

    public h(i iVar, m0 m0Var) {
        this.f154429e = iVar;
        this.f154428d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$6$1");
        m0 m0Var = this.f154428d;
        i iVar = this.f154429e;
        String str = iVar.f154474d;
        m0Var.i(str, iVar.f154475e, iVar.f154476f, iVar.f154477g, iVar.f154478h, iVar.f154479i, iVar.f154480m, new r(iVar.f154481n, str));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$6$1");
    }
}
