package iv3;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class u0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f273032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f273033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f273034f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f273035g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f273036h;

    public u0(float f16, float f17, q1 q1Var, float f18, float f19) {
        this.f273032d = f16;
        this.f273033e = f17;
        this.f273034f = q1Var;
        this.f273035g = f18;
        this.f273036h = f19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startBreezeAnim$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        float f17 = this.f273033e;
        float f18 = this.f273032d;
        q1 q1Var = this.f273034f;
        if (fFloatValue < 0.25f) {
            float f19 = 1;
            float interpolation = f19 - uu3.p4.f375976a.f().getInterpolation(fFloatValue / 0.25f);
            float f26 = f18 + ((f19 - f18) * interpolation);
            float f27 = f17 + (interpolation * (f19 - f17));
            ViewGroup viewGroupG = q1Var.G();
            if (viewGroupG != null) {
                viewGroupG.setScaleX(f26);
            }
            ViewGroup viewGroupG2 = q1Var.G();
            if (viewGroupG2 != null) {
                viewGroupG2.setScaleY(f27);
            }
        } else if (fFloatValue < 0.25f || fFloatValue >= 0.75f) {
            ViewGroup viewGroupG3 = q1Var.G();
            if (viewGroupG3 != null) {
                viewGroupG3.setScaleX(1.0f);
            }
            ViewGroup viewGroupG4 = q1Var.G();
            if (viewGroupG4 != null) {
                viewGroupG4.setScaleY(1.0f);
            }
        } else {
            float interpolation2 = uu3.p4.f375976a.f().getInterpolation((fFloatValue - 0.25f) / 0.75f);
            ViewGroup viewGroupG5 = q1Var.G();
            if (viewGroupG5 != null) {
                viewGroupG5.setScaleX(f18 + ((1 - f18) * interpolation2));
            }
            ViewGroup viewGroupG6 = q1Var.G();
            if (viewGroupG6 != null) {
                viewGroupG6.setScaleY(f17 + ((1 - f17) * interpolation2));
            }
        }
        float f28 = this.f273036h;
        float f29 = this.f273035g;
        if (fFloatValue > 0.125f && fFloatValue < 0.375f) {
            float interpolation3 = uu3.p4.f375976a.f().getInterpolation((fFloatValue - 0.125f) / 0.25f);
            float f36 = 1;
            float f37 = ((f29 - f36) * interpolation3) + f36;
            float f38 = f36 + ((f28 - f36) * interpolation3);
            ViewGroup viewGroupH = q1Var.H();
            if (viewGroupH != null) {
                viewGroupH.setScaleX(f37);
            }
            ViewGroup viewGroupH2 = q1Var.H();
            if (viewGroupH2 != null) {
                viewGroupH2.setScaleY(f38);
            }
        } else if (fFloatValue < 0.375f || fFloatValue >= 0.75f) {
            ViewGroup viewGroupH3 = q1Var.H();
            if (viewGroupH3 != null) {
                viewGroupH3.setScaleX(1.0f);
            }
            ViewGroup viewGroupH4 = q1Var.H();
            if (viewGroupH4 != null) {
                viewGroupH4.setScaleY(1.0f);
            }
        } else {
            float f39 = 1;
            float interpolation4 = f39 - uu3.p4.f375976a.f().getInterpolation((fFloatValue - 0.375f) / 0.375f);
            float f46 = ((f29 - f39) * interpolation4) + f39;
            float f47 = f39 + ((f28 - f39) * interpolation4);
            ViewGroup viewGroupH5 = q1Var.H();
            if (viewGroupH5 != null) {
                viewGroupH5.setScaleX(f46);
            }
            ViewGroup viewGroupH6 = q1Var.H();
            if (viewGroupH6 != null) {
                viewGroupH6.setScaleY(f47);
            }
        }
        q1Var.j();
        ViewGroup viewGroupH7 = q1Var.H();
        if (viewGroupH7 != null) {
            viewGroupH7.getScaleX();
        }
        ViewGroup viewGroupH8 = q1Var.H();
        if (viewGroupH8 != null) {
            viewGroupH8.getScaleY();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$startBreezeAnim$1");
    }
}
