package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class g2 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ ImageView f155469a;

    public g2(k2 k2Var, ImageView imageView) {
        this.f155469a = imageView;
    }

    @Override // mx3.e0
    public void b(String str) {
        ImageView imageView = this.f155469a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet$3");
        try {
            imageView.setImageBitmap(com.tencent.mm.sdk.platformtools.x.F(str, null));
            imageView.setVisibility(0);
        } catch (Exception e16) {
            StringBuilder sb6 = new StringBuilder("%s");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(com.tencent.mm.sdk.platformtools.c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageBottomSheet", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet$3");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet$3");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet$3");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet$3");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSheet$3");
    }
}
