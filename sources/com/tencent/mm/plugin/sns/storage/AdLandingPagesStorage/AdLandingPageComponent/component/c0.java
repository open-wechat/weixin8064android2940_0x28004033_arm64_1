package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes6.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ yb0.r2 f155374d;

    /* renamed from: e */
    public final /* synthetic */ String f155375e;

    /* renamed from: f */
    public final /* synthetic */ String f155376f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f155377g;

    /* renamed from: h */
    public final /* synthetic */ boolean f155378h;

    public c0(e0 e0Var, yb0.r2 r2Var, String str, String str2, Bundle bundle, boolean z16) {
        this.f155374d = r2Var;
        this.f155375e = str;
        this.f155376f = str2;
        this.f155377g = bundle;
        this.f155378h = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback$1");
        try {
            yb0.r2 r2Var = this.f155374d;
            if (r2Var != null) {
                ((gj4.m) r2Var).M(this.f155375e, this.f155376f, gj4.a.a(this.f155377g), this.f155378h);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatWebView", "In jsapi onHandleEnd method, it happens something unwanted!", null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatWebViewComponent$AdWebViewStubCallback$1");
    }
}
