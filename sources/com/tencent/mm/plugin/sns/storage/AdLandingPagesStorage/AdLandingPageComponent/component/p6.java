package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f155673d;

    /* renamed from: e */
    public final /* synthetic */ q6 f155674e;

    public p6(q6 q6Var, Bitmap bitmap) {
        this.f155674e = q6Var;
        this.f155673d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$3$1");
        u6 u6Var = this.f155674e.f155694e;
        u6Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setImageView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet");
        Bitmap bitmap = this.f155673d;
        if (bitmap == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagePureImageComponet", "when set image the bmp is null!", null);
            SnsMethodCalculate.markEndTimeMs("setImageView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet");
        } else if (u6Var.f155806t == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagePureImageComponet", "when set image the imageView is null!", null);
            SnsMethodCalculate.markEndTimeMs("setImageView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet");
        } else if (bitmap.getWidth() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagePureImageComponet", "when set image the bmp.getWidth is 0!", null);
            SnsMethodCalculate.markEndTimeMs("setImageView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet");
        } else {
            u6Var.f155806t.setImageBitmap(bitmap);
            u6Var.f155807u.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("setImageView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$3$1");
    }
}
