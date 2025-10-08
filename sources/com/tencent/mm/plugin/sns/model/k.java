package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f154572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f154573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f154574f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154575g;

    public k(AdLandingPagesProxy adLandingPagesProxy, int i16, String str, long j16) {
        this.f154575g = adLandingPagesProxy;
        this.f154572d = i16;
        this.f154573e = str;
        this.f154574f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7");
        ((v80.q2) ((w80.n2) bv4.n0.c(w80.n2.class))).getClass();
        new com.tencent.mm.plugin.scanner.x().a(this.f154572d, new w80.x1(this.f154573e)).b(new j(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$7");
    }
}
