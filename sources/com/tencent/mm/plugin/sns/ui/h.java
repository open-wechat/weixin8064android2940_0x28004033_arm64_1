package com.tencent.mm.plugin.sns.ui;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h extends Animation {

    /* renamed from: d */
    public final /* synthetic */ int f158661d;

    /* renamed from: e */
    public final /* synthetic */ int f158662e;

    /* renamed from: f */
    public final /* synthetic */ j f158663f;

    public h(j jVar, int i16, int i17) {
        this.f158663f = jVar;
        this.f158661d = i16;
        this.f158662e = i17;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f16, Transformation transformation) {
        SnsMethodCalculate.markStartTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper$4");
        j jVar = this.f158663f;
        ((RelativeLayout.LayoutParams) jVar.f159549n.getLayoutParams()).bottomMargin = f16 == 1.0f ? 0 : (int) ((this.f158661d - this.f158662e) * (1.0f - f16));
        jVar.f159549n.requestLayout();
        SnsMethodCalculate.markEndTimeMs("applyTransformation", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper$4");
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        SnsMethodCalculate.markStartTimeMs("willChangeBounds", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper$4");
        SnsMethodCalculate.markEndTimeMs("willChangeBounds", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper$4");
        return true;
    }
}
