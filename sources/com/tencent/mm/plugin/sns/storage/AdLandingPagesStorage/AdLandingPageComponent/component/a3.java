package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a3 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nx3.x f155318a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f155319b;

    public a3(b3 b3Var, nx3.x xVar) {
        this.f155319b = b3Var;
        this.f155318a = xVar;
    }

    @Override // mx3.e0
    public void b(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageCircleImgComp$1");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, options);
            this.f155319b.L(bitmapF);
            or3.a.c(this.f155318a.imgeUrl, bitmapF, options);
        } catch (Exception e16) {
            StringBuilder sb6 = new StringBuilder("%s");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(com.tencent.mm.sdk.platformtools.c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageCircleImgComp", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageCircleImgComp$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageCircleImgComp$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageCircleImgComp$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageCircleImgComp$1");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageCircleImgComp$1");
    }
}
