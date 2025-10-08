package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Bitmap;
import android.util.TypedValue;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l6 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m6 f155597a;

    public l6(m6 m6Var) {
        this.f155597a = m6Var;
    }

    @Override // mx3.e0
    public void b(String str) throws Throwable {
        m6 m6Var = this.f155597a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent$1");
        try {
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            ImageView imageView = m6Var.f155617u;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            imageView.setImageBitmap(bitmapF);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            TextView textView = m6Var.f155615s;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            float fL = (m6Var.f155307e.f315130m - m6.L(m6Var, textView)) - TypedValue.applyDimension(1, 3.0f, m6Var.f155306d.getResources().getDisplayMetrics());
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            nx3.k0 k0VarN = m6Var.N();
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            int i16 = (int) (fL - (k0VarN.H * fL));
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            ImageView imageView2 = m6Var.f155617u;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
            int i17 = layoutParams.leftMargin;
            layoutParams.setMargins(i17, layoutParams.topMargin, i16, i17);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            ImageView imageView3 = m6Var.f155617u;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent");
            imageView3.setLayoutParams(layoutParams);
        } catch (Exception e16) {
            StringBuilder sb6 = new StringBuilder("%s");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(com.tencent.mm.sdk.platformtools.c4.c(e16));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageProcessBarComponent", sb6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent$1");
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageProcessBarComponent$1");
    }
}
