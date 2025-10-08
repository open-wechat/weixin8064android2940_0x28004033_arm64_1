package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q84 f154391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pw3.q0 f154392e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f154393f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f154394g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154395h;

    public f(AdLandingPagesProxy adLandingPagesProxy, q84 q84Var, pw3.q0 q0Var, String str, String str2) {
        this.f154395h = adLandingPagesProxy;
        this.f154391d = q84Var;
        this.f154392e = q0Var;
        this.f154393f = str;
        this.f154394g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$4");
        l4.Zb().c(new q(this.f154395h, this.f154391d.f408099d));
        m0 m0VarZb = l4.Zb();
        q84 q84Var = this.f154391d;
        pw3.q0 q0Var = this.f154392e;
        com.tencent.mm.storage.w6 w6VarD = com.tencent.mm.storage.w6.d();
        w6VarD.f183871b = (int) (System.currentTimeMillis() / 1000);
        m0VarZb.g(q84Var, 8, q0Var, w6VarD, this.f154393f, this.f154394g);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$4");
    }
}
