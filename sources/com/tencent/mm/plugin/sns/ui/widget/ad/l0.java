package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import uu3.p4;

/* loaded from: classes3.dex */
public final class l0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f161161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f161162f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f161163g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f161164h;

    public l0(v0 v0Var, List list, List list2, List list3, List list4) {
        this.f161160d = v0Var;
        this.f161161e = list;
        this.f161162f = list2;
        this.f161163g = list3;
        this.f161164h = list4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$11");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        int i16 = 0;
        while (i16 < 2) {
            float f17 = i16 == 0 ? fFloatValue - 0.2f : fFloatValue;
            if (f17 < 0.0f) {
                f17 = 0.0f;
            }
            if (f17 > 1.5f) {
                f17 = 1.5f;
            }
            float interpolation = p4.f375976a.e().getInterpolation(f17 / 1.5f);
            v0 v0Var = this.f161160d;
            if (v0Var.E().size() > i16) {
                List list = this.f161161e;
                if (list.size() > i16) {
                    List list2 = this.f161162f;
                    if (list2.size() > i16) {
                        List list3 = this.f161163g;
                        if (list3.size() > i16) {
                            List list4 = this.f161164h;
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
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$processTwoImageViews$11");
    }
}
