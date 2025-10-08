package com.tencent.mm.plugin.sns.ui;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ x9 f160902d;

    public w9(x9 x9Var) {
        this.f160902d = x9Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6$1");
        x9 x9Var = this.f160902d;
        if (oa.d(x9Var.f161635p) == null || oa.i(x9Var.f161635p) == null || oa.k(x9Var.f161635p) == null || oa.k(x9Var.f161635p).alphaAnimBtnInfo == null) {
            SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6$1");
            return;
        }
        oa oaVar = x9Var.f161635p;
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        boolean zO = oaVar.o();
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (!zO) {
            float fA = s65.x.a(oa.d(x9Var.f161635p), 4.0f);
            oa oaVar2 = x9Var.f161635p;
            int color = oa.d(oaVar2).getResources().getColor(R.color.a4n);
            SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            StateListDrawable stateListDrawableN = oaVar2.n(fA, color);
            SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            oa.i(x9Var.f161635p).setBackground(stateListDrawableN);
            oa.i(x9Var.f161635p).setTextColor(oa.d(x9Var.f161635p).getResources().getColor(R.color.a4o));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdCardActionBtnCtrl", "btn is not enable!", null);
            SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6$1");
            return;
        }
        float fFloatValue = 0.0f;
        if (valueAnimator != null) {
            try {
                fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", e16.toString(), null);
            }
        }
        int color2 = oa.d(x9Var.f161635p).getResources().getColor(R.color.ff);
        oa oaVar3 = x9Var.f161635p;
        int iF = oa.f(oaVar3, color2, oa.k(oaVar3).btnDarkColor, oa.k(x9Var.f161635p).btnColor);
        oa oaVar4 = x9Var.f161635p;
        oa.i(x9Var.f161635p).setTextColor(x3.b.c(iF, oa.f(oaVar4, color2, oa.k(oaVar4).alphaAnimBtnInfo.f156290e, oa.k(x9Var.f161635p).alphaAnimBtnInfo.f156288c), fFloatValue));
        int color3 = oa.d(x9Var.f161635p).getResources().getColor(R.color.c0);
        int color4 = oa.d(x9Var.f161635p).getResources().getColor(R.color.c1);
        oa oaVar5 = x9Var.f161635p;
        int iF2 = oa.f(oaVar5, color3, oa.k(oaVar5).btnBgDarkColor, oa.k(x9Var.f161635p).btnBgColor);
        oa oaVar6 = x9Var.f161635p;
        int iC = x3.b.c(iF2, oa.f(oaVar6, color3, oa.k(oaVar6).alphaAnimBtnInfo.f156291f, oa.k(x9Var.f161635p).alphaAnimBtnInfo.f156289d), fFloatValue);
        oa oaVar7 = x9Var.f161635p;
        int iF3 = oa.f(oaVar7, color4, oa.k(oaVar7).btnBgDarkColor, oa.k(x9Var.f161635p).btnBgColor);
        oa oaVar8 = x9Var.f161635p;
        int iC2 = x3.b.c(x3.b.c(iF3, oa.f(oaVar8, color4, oa.k(oaVar8).alphaAnimBtnInfo.f156291f, oa.k(x9Var.f161635p).alphaAnimBtnInfo.f156289d), fFloatValue), -16777216, 0.125f);
        float fA2 = s65.x.a(oa.d(x9Var.f161635p), 4.0f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        ShapeDrawable shapeDrawableP = oa.p(oa.d(x9Var.f161635p), iC2, fA2);
        ShapeDrawable shapeDrawableP2 = oa.p(oa.d(x9Var.f161635p), iC, fA2);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableP);
        stateListDrawable.addState(new int[0], shapeDrawableP2);
        oa.i(x9Var.f161635p).setBackground(stateListDrawable);
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$6$1");
    }
}
