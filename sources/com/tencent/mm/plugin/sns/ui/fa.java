package com.tencent.mm.plugin.sns.ui;

import android.animation.AnimatorSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fa extends la {
    public fa(ma maVar, ka kaVar, AnimatorSet animatorSet) {
        super(kaVar, animatorSet);
    }

    @Override // com.tencent.mm.plugin.sns.ui.la
    public void a(oa oaVar, float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$2");
        oaVar.r(f16);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$SellingPointAnim$2");
    }
}
