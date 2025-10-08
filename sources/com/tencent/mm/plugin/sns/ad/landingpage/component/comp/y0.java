package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y0 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f153260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f153261b;

    public y0(e1 e1Var, long j16) {
        this.f153261b = e1Var;
        this.f153260a = j16;
    }

    @Override // mx3.e0
    public void b(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$5");
        long jCurrentTimeMillis = System.currentTimeMillis();
        BitmapFactory.Options options = new BitmapFactory.Options();
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, options);
        e1 e1Var = this.f153261b;
        e1Var.A.setCover(bitmapF);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent");
        e1Var.c0(jCurrentTimeMillis2, this.f153260a);
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent");
        or3.a.c(e1.X(e1Var).thumbUrl, bitmapF, options);
        or3.d.b(bitmapF != null);
        or3.d.c(bitmapF != null, e1.X(e1Var).thumbUrl, "generalVideoThumbDownload");
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$5");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$5");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$5");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$5");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingGeneralVideoComponent$5");
    }
}
