package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import uu3.p4;

/* loaded from: classes3.dex */
public final class y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161220d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f161221e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f161222f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f161223g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f161224h;

    public y(v0 v0Var, List list, List list2, List list3, List list4) {
        this.f161220d = v0Var;
        this.f161221e = list;
        this.f161222f = list2;
        this.f161223g = list3;
        this.f161224h = list4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        float f16;
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processThreeImageViews$11");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f17 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f17 != null ? f17.floatValue() : 0.0f;
        int i16 = 0;
        while (i16 < 3) {
            if (i16 == 0) {
                f16 = fFloatValue - 0.4f;
            } else {
                f16 = i16 == 1 ? fFloatValue - 0.2f : fFloatValue;
                if (f16 < 0.0f) {
                    f16 = 0.0f;
                }
            }
            if (f16 > 1.5f) {
                f16 = 1.5f;
            }
            float interpolation = p4.f375976a.e().getInterpolation(f16 / 1.5f);
            v0 v0Var = this.f161220d;
            if (v0Var.E().size() > i16) {
                List list = this.f161221e;
                if (list.size() > i16) {
                    List list2 = this.f161222f;
                    if (list2.size() > i16) {
                        List list3 = this.f161223g;
                        if (list3.size() > i16) {
                            List list4 = this.f161224h;
                            if (list4.size() > i16) {
                                float fFloatValue2 = ((Number) list.get(i16)).floatValue() * interpolation;
                                ((ImageView) v0Var.E().get(i16)).setTranslationX(fFloatValue2);
                                if (((Number) list3.get(i16)).floatValue() < 0.0f && fFloatValue2 > ((Number) list4.get(i16)).floatValue()) {
                                    list3.set(i16, Float.valueOf(fFloatValue));
                                }
                                ((ImageView) v0Var.E().get(i16)).setTranslationY(0.0f);
                                ((ImageView) v0Var.E().get(i16)).setAlpha(1.0f - interpolation);
                                if (((Number) list3.get(i16)).floatValue() > 0.0f) {
                                    float fFloatValue3 = (fFloatValue - ((Number) list3.get(i16)).floatValue()) / 0.1f;
                                    float f18 = fFloatValue3 <= 1.0f ? fFloatValue3 : 1.0f;
                                    if (f18 < 0.0f) {
                                        f18 = 0.0f;
                                    }
                                    list2.set(i16, Float.valueOf((float) (f18 * 0.05d)));
                                }
                            }
                        }
                    }
                }
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processThreeImageViews$11");
    }
}
