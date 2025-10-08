package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e6 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ String f155435a;

    /* renamed from: b */
    public final /* synthetic */ g6 f155436b;

    public e6(g6 g6Var, String str) {
        this.f155436b = g6Var;
        this.f155435a = str;
    }

    @Override // mx3.e0
    public void b(String str) throws Throwable {
        String str2 = this.f155435a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$1");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, options);
            this.f155436b.N(bitmapF);
            or3.a.c(str2, bitmapF, options);
            boolean z16 = true;
            or3.d.b(bitmapF != null);
            if (bitmapF == null) {
                z16 = false;
            }
            or3.d.c(z16, str2, "panoramaImgDownload");
        } catch (Exception e16) {
            or3.d.b(false);
            or3.d.c(false, str2, "panoramaImgDownloadExp");
            StringBuilder sb6 = new StringBuilder("%s");
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(com.tencent.mm.sdk.platformtools.c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPagePanoramaImageComponent", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$1");
        g6 g6Var = this.f155436b;
        g6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("startLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        g6Var.f155473t.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("startLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$1");
        g6 g6Var = this.f155436b;
        g6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("stopLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        g6Var.f155473t.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("stopLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePanoramaImageComponent$1");
    }
}
