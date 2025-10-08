package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f153407a = new m0();

    public final ObjectAnimator a(View view, n0 n0Var, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("createHideAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("createHideAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
            return null;
        }
        if (n0Var == null) {
            SnsMethodCalculate.markEndTimeMs("createHideAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f16, f17);
        SnsMethodCalculate.markStartTimeMs("getControlX1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlX1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markStartTimeMs("getControlY1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlY1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markStartTimeMs("getControlX2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlX2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markStartTimeMs("getControlY2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlY2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(n0Var.f153412a, n0Var.f153413b, n0Var.f153414c, 1.0f));
        SnsMethodCalculate.markStartTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        objectAnimatorOfFloat.setDuration(n0Var.f153415d);
        SnsMethodCalculate.markEndTimeMs("createHideAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
        return objectAnimatorOfFloat;
    }

    public final ObjectAnimator b(View view, n0 n0Var, float f16, float f17) {
        SnsMethodCalculate.markStartTimeMs("createShowAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("createShowAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
            return null;
        }
        if (n0Var == null) {
            SnsMethodCalculate.markEndTimeMs("createShowAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f16, f17);
        SnsMethodCalculate.markStartTimeMs("getControlX1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlX1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markStartTimeMs("getControlY1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlY1", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markStartTimeMs("getControlX2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlX2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markStartTimeMs("getControlY2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getControlY2", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(n0Var.f153412a, n0Var.f153413b, n0Var.f153414c, 1.0f));
        SnsMethodCalculate.markStartTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        SnsMethodCalculate.markEndTimeMs("getDuration", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.ControlParam");
        objectAnimatorOfFloat.setDuration(n0Var.f153415d);
        SnsMethodCalculate.markEndTimeMs("createShowAlphaAnim", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AnimHelper");
        return objectAnimatorOfFloat;
    }
}
