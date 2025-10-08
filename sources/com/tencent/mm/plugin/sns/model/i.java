package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f154475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f154476f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f154477g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f154478h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f154479i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f154480m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154481n;

    public i(AdLandingPagesProxy adLandingPagesProxy, String str, String str2, String str3, int i16, boolean z16, int i17, boolean z17) {
        this.f154481n = adLandingPagesProxy;
        this.f154474d = str;
        this.f154475e = str2;
        this.f154476f = str3;
        this.f154477g = i16;
        this.f154478h = z16;
        this.f154479i = i17;
        this.f154480m = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$6");
        rg0.j1.e().j(new h(this, l4.Zb()));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$6");
    }
}
