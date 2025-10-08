package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.view.animation.AlphaAnimation;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h8 implements wx3.c0 {

    /* renamed from: a */
    public final /* synthetic */ i8 f155503a;

    public h8(i8 i8Var) {
        this.f155503a = i8Var;
    }

    @Override // wx3.c0
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
        i8 i8Var = this.f155503a;
        if (!i8Var.B) {
            i8Var.N("com.tencent.mm.adlanding.sphereimage.next_page_view_alpha_half");
            i8Var.B = true;
        }
        i8Var.C.removeMessages(1);
        SnsMethodCalculate.markEndTimeMs("onTouchBegin", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
    }

    @Override // wx3.c0
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onAngleChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
        i8 i8Var = this.f155503a;
        if (!i8Var.B) {
            i8Var.N("com.tencent.mm.adlanding.sphereimage.next_page_view_alpha_half");
            i8Var.B = true;
        }
        i8Var.C.removeMessages(1);
        i8Var.C.sendEmptyMessageDelayed(1, 3000L);
        SnsMethodCalculate.markEndTimeMs("onAngleChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
    }

    @Override // wx3.c0
    public void c() {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
        i8 i8Var = this.f155503a;
        i8Var.C.removeMessages(1);
        i8Var.C.sendEmptyMessageDelayed(1, 3000L);
        SnsMethodCalculate.markStartTimeMs("access$008", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        i8Var.f155532z++;
        SnsMethodCalculate.markEndTimeMs("access$008", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
    }

    @Override // wx3.c0
    public void d(String str) {
        SnsMethodCalculate.markStartTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
        StringBuilder sb6 = new StringBuilder("onUpdateImage, isFirstShow=");
        i8 i8Var = this.f155503a;
        sb6.append(i8Var.f155529w);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", sb6.toString(), null);
        SnsMethodCalculate.markStartTimeMs("stopLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        i8Var.f155526t.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("stopLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        if (i8Var.f155528v.getVisibility() == 0) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new d8(this));
            i8Var.f155528v.startAnimation(alphaAnimation);
        }
        if (i8Var.f155529w) {
            i8Var.f155529w = false;
            com.tencent.mm.sdk.platformtools.q3 q3Var = i8Var.C;
            q3Var.postDelayed(new f8(this), 2500L);
            long j16 = i8Var.L().F;
            if (j16 < 800) {
                j16 = 800;
            }
            q3Var.postDelayed(new g8(this, j16), j16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "enable sensor, isFirstShow=false", null);
            i8Var.f155525s.setSensorEnabled(true);
        }
        SnsMethodCalculate.markEndTimeMs("onUpdateImage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
    }

    @Override // wx3.c0
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$3");
    }
}
