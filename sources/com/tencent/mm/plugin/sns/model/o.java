package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class o implements mx3.h {

    /* renamed from: a, reason: collision with root package name */
    public final String f154767a;

    /* renamed from: b, reason: collision with root package name */
    public final String f154768b;

    /* renamed from: c, reason: collision with root package name */
    public final int f154769c;

    /* renamed from: d, reason: collision with root package name */
    public final int f154770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154771e;

    public o(AdLandingPagesProxy adLandingPagesProxy, String str, String str2, boolean z16, int i16, int i17) {
        this.f154771e = adLandingPagesProxy;
        this.f154768b = str2;
        this.f154767a = str;
        this.f154769c = i16;
        this.f154770d = i17;
    }

    @Override // mx3.h
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onPkgRemoved", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$ApkInstallCallback");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "pkg %s removed", str);
        if (!x8.K0(str) && str.equals(this.f154768b)) {
            this.f154771e.deleteDeferredDeepLinkMM(str);
        }
        SnsMethodCalculate.markEndTimeMs("onPkgRemoved", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$ApkInstallCallback");
    }

    @Override // mx3.h
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onPkgInstalled", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$ApkInstallCallback");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "pkg %s installed", str);
        mx3.k kVarG = mx3.k.g();
        String str2 = this.f154767a;
        kVarG.s(5, str2);
        mx3.k.g().q(4001011, str2, new mx3.g(this.f154769c));
        cr3.m.a(this.f154770d, 106);
        SnsMethodCalculate.markEndTimeMs("onPkgInstalled", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$ApkInstallCallback");
    }
}
