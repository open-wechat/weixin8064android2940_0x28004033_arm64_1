package com.tencent.mm.plugin.sns.ui;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes4.dex */
public class tb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160645d;

    public tb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f160645d = snsAdNativeLandingPagesUI;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$24");
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$6100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160645d;
        snsAdNativeLandingPagesUI.getClass();
        SnsMethodCalculate.markStartTimeMs("doPlayExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (snsAdNativeLandingPagesUI.P1 == null) {
            snsAdNativeLandingPagesUI.P1 = new jy3.i(snsAdNativeLandingPagesUI, snsAdNativeLandingPagesUI.f156985o, snsAdNativeLandingPagesUI.f157012x);
            AdLandingPagesProxy.getInstance().playTimelineBackAnimation(0L);
            Bundle bundle = new Bundle();
            bundle.putInt("param_thumb_left", snsAdNativeLandingPagesUI.f156994r);
            bundle.putInt("param_thumb_top", snsAdNativeLandingPagesUI.f156991q);
            bundle.putInt("param_thumb_width", snsAdNativeLandingPagesUI.f156997s);
            bundle.putInt("param_thumb_height", snsAdNativeLandingPagesUI.f157000t);
            Drawable drawable = snsAdNativeLandingPagesUI.f156985o.getDrawable();
            bundle.putInt("param_target_width", drawable != null ? drawable.getIntrinsicWidth() : 0);
            bundle.putInt("param_target_height", drawable != null ? drawable.getIntrinsicHeight() : 0);
            snsAdNativeLandingPagesUI.P1.a(bundle);
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y yVar = snsAdNativeLandingPagesUI.V1;
        if (yVar != null) {
            yVar.P();
        }
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.i8 i8VarP7 = snsAdNativeLandingPagesUI.p7();
        Bitmap bitmapW = null;
        if (i8VarP7 != null) {
            SnsMethodCalculate.markStartTimeMs("isFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            SnsMethodCalculate.markEndTimeMs("isFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            SnsMethodCalculate.markStartTimeMs("doExitAnimForFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            if (i8VarP7.f155527u.getVisibility() == 0) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(i8VarP7.f155527u, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.start();
            }
            i8VarP7.N("com.tencent.mm.adlanding.sphereimage.next_page_view_hide");
            SnsMethodCalculate.markEndTimeMs("doExitAnimForFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            SnsMethodCalculate.markStartTimeMs("getCurFrameBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            try {
                Bitmap bitmap = i8VarP7.f155525s.getBitmap();
                StringBuilder sb6 = new StringBuilder("getCurFrameBitmap, w=");
                sb6.append(bitmap == null ? 0 : bitmap.getWidth());
                sb6.append(", h=");
                sb6.append(bitmap == null ? 0 : bitmap.getHeight());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", sb6.toString(), null);
                SnsMethodCalculate.markEndTimeMs("getCurFrameBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
                bitmapW = bitmap;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "getCurFrameBitmap exp:" + th6.toString(), null);
                SnsMethodCalculate.markEndTimeMs("getCurFrameBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            }
        }
        if (bitmapW == null && !snsAdNativeLandingPagesUI.f157012x) {
            bitmapW = com.tencent.mm.sdk.platformtools.x.W(snsAdNativeLandingPagesUI.H1);
        }
        if (bitmapW != null) {
            snsAdNativeLandingPagesUI.f156985o.setImageBitmap(bitmapW);
        }
        snsAdNativeLandingPagesUI.N2.setAlpha(0.0f);
        snsAdNativeLandingPagesUI.P1.c(new ub(snsAdNativeLandingPagesUI));
        snsAdNativeLandingPagesUI.P1.d(0L);
        SnsMethodCalculate.markEndTimeMs("doPlayExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("access$6100", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$24");
    }
}
