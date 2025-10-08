package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p2 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f155667a;

    public p2(z2 z2Var) {
        this.f155667a = z2Var;
    }

    @Override // mx3.e0
    public void b(String str) {
        z2 z2Var = this.f155667a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$1");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBtnComponent", "onDownloaded, path=" + str, null);
            Drawable drawableG = bv3.z.g(z2Var.f156137v.getResources(), str);
            z2Var.f156137v.setBackground(drawableG);
            if (drawableG != null && z2Var.V().f315137t > 0.0f && drawableG.getIntrinsicHeight() > 0) {
                z2Var.f156137v.setLayoutParams(new FrameLayout.LayoutParams((int) ((z2Var.V().f315137t * drawableG.getIntrinsicWidth()) / drawableG.getIntrinsicHeight()), (int) z2Var.V().f315137t));
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", "the backgroundCoverUrl is set error ,because " + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$1");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$1");
    }
}
