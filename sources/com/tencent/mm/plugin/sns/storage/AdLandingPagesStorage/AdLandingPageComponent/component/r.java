package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class r implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ y f155707a;

    public r(y yVar) {
        this.f155707a = yVar;
    }

    @Override // mx3.e0
    public void b(String str) {
        y yVar = this.f155707a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$3");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFloatBarCompWrapper", "refreshView bkg onDownloaded, path=" + str, null);
        try {
            Drawable drawableG = bv3.z.g(yVar.f156108s.getResources(), str);
            if (drawableG != null) {
                yVar.f156110u.setBackgroundDrawable(drawableG);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView bkg download exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$3");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$3");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$3");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$3");
        com.tencent.mm.sdk.platformtools.m2.e("AdLandingFloatBarCompWrapper", "refreshView bkg onDownloadError", null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$3");
    }
}
