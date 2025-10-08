package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class q implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ String f155679a;

    /* renamed from: b */
    public final /* synthetic */ y f155680b;

    public q(y yVar, String str) {
        this.f155680b = yVar;
        this.f155679a = str;
    }

    @Override // mx3.e0
    public void b(String str) {
        y yVar = this.f155680b;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$2");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "refreshView icon onDownloaded, path=" + str, null);
        try {
            yVar.f156111v.setImageBitmap(com.tencent.mm.sdk.platformtools.x.F(str, null));
            yVar.f156115z.setVisibility(0);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView icon download exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$2");
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView icon onDownloadError, url=" + this.f155679a, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$2");
    }
}
