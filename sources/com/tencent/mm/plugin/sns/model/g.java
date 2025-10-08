package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f154406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f154407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f154408f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154409g;

    public g(AdLandingPagesProxy adLandingPagesProxy, q84 q84Var, String str, String str2) {
        this.f154409g = adLandingPagesProxy;
        this.f154406d = q84Var;
        this.f154407e = str;
        this.f154408f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$5");
        l4.Zb().c(new q(this.f154409g, this.f154406d.f408099d));
        m0 m0VarZb = l4.Zb();
        q84 q84Var = this.f154406d;
        com.tencent.mm.storage.w6 w6VarD = com.tencent.mm.storage.w6.d();
        w6VarD.f183871b = (int) (System.currentTimeMillis() / 1000);
        m0VarZb.g(q84Var, 4, null, w6VarD, this.f154407e, this.f154408f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$5");
    }
}
