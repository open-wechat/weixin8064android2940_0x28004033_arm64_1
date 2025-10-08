package com.tencent.mm.plugin.sns.ui;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public abstract class la implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final ka f159722d;

    /* renamed from: e, reason: collision with root package name */
    public final AnimatorSet f159723e;

    public la(ka kaVar, AnimatorSet animatorSet) {
        this.f159722d = kaVar;
        this.f159723e = animatorSet;
    }

    public abstract void a(oa oaVar, float f16);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj;
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$SellAnimatorUpdateListener");
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ka kaVar = this.f159722d;
        kaVar.getClass();
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$RefWrapper");
        WeakReference weakReference = kaVar.f159649a;
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$RefWrapper");
            obj = null;
        } else {
            obj = weakReference.get();
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$RefWrapper");
        }
        oa oaVar = (oa) obj;
        if (oaVar != null) {
            a(oaVar, fFloatValue);
        } else {
            this.f159723e.cancel();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$SellAnimatorUpdateListener");
    }
}
