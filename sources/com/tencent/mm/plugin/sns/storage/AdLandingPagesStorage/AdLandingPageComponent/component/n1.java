package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n1 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f155627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f155628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f155629c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pw3.a0 f155630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f155631e;

    public n1(v0 v0Var, String str, String str2, boolean z16, pw3.a0 a0Var) {
        this.f155631e = v0Var;
        this.f155627a = str;
        this.f155628b = str2;
        this.f155629c = z16;
        this.f155630d = a0Var;
    }

    @Override // mx3.e0
    public void b(String str) {
        String str2 = this.f155628b;
        v0 v0Var = this.f155631e;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$9");
        StringBuilder sb6 = new StringBuilder("onDownloaded succ, imageUrl=");
        String str3 = this.f155627a;
        sb6.append(str3);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", sb6.toString(), null);
        try {
            String strL = mx3.t0.l("adId", str3);
            if (TextUtils.isEmpty(strL) || !com.tencent.mm.vfs.w6.k(strL)) {
                v0.P(v0Var);
                v0.Q(v0Var, str2, false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "onDownloaded, local file exists, imageUrl=" + str3, null);
                boolean z16 = this.f155629c;
                pw3.a0 a0Var = this.f155630d;
                if (z16) {
                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                    pw3.z zVar = v0Var.C;
                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                    a0Var.k(strL, str3, zVar);
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                    pw3.z zVar2 = v0Var.C;
                    SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                    a0Var.l(strL, str3, zVar2);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "onDownloaded exp=" + th6.toString(), null);
            v0.P(v0Var);
            v0.Q(v0Var, str2, false);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$9");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$9");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$9");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$9");
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "onDownloadError, imageUrl=" + this.f155627a, null);
        v0 v0Var = this.f155631e;
        v0.P(v0Var);
        v0.Q(v0Var, this.f155628b, false);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$9");
    }
}
