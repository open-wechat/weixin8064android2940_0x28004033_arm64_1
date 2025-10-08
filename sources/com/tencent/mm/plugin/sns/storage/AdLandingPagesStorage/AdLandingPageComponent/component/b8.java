package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class b8 implements wx3.u {

    /* renamed from: a */
    public final /* synthetic */ i8 f155349a;

    public b8(i8 i8Var) {
        this.f155349a = i8Var;
    }

    @Override // wx3.u
    public void a(boolean z16, String str, Bitmap bitmap, String str2) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "ImageLoader onFinish, isSucc=" + z16 + ", errInfo=" + str, null);
        i8 i8Var = this.f155349a;
        i8Var.f155525s.j(bitmap, str2);
        if (!z16) {
            SnsMethodCalculate.markStartTimeMs("stopLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            i8Var.f155526t.setVisibility(8);
            SnsMethodCalculate.markEndTimeMs("stopLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$1");
    }

    @Override // wx3.u
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "ImageLoader onStart", null);
        Bitmap bitmapB = wx3.v.b(str, "scene_ad_landing");
        i8 i8Var = this.f155349a;
        if (bitmapB != null) {
            i8Var.f155528v.setImageBitmap(bitmapB);
            i8Var.f155528v.setVisibility(0);
        } else {
            i8Var.getClass();
            SnsMethodCalculate.markStartTimeMs("startLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            i8Var.f155526t.setVisibility(0);
            SnsMethodCalculate.markEndTimeMs("startLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$1");
    }
}
