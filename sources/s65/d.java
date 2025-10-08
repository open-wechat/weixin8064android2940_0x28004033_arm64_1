package s65;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.tencent.mm.view.AnimationLayout;

/* loaded from: classes3.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final Matrix f352377d = new Matrix();

    /* renamed from: e */
    public final /* synthetic */ float f352378e;

    /* renamed from: f */
    public final /* synthetic */ float f352379f;

    /* renamed from: g */
    public final /* synthetic */ float f352380g;

    /* renamed from: h */
    public final /* synthetic */ float f352381h;

    /* renamed from: i */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f352382i;

    /* renamed from: m */
    public final /* synthetic */ AnimationLayout f352383m;

    public d(AnimationLayout animationLayout, float f16, float f17, float f18, float f19, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f352383m = animationLayout;
        this.f352378e = f16;
        this.f352379f = f17;
        this.f352380g = f18;
        this.f352381h = f19;
        this.f352382i = animatorUpdateListener;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f16 = this.f352378e;
        float f17 = this.f352379f;
        if (f16 > 1.0f || f17 > 1.0f) {
            float f18 = this.f352381h;
            float f19 = this.f352380g;
            Matrix matrix = this.f352377d;
            AnimationLayout animationLayout = this.f352383m;
            if (f16 > 1.0f) {
                matrix.setScale(((f19 * fFloatValue) / f18) + (1.0f - fFloatValue), 1.0f, animationLayout.f199982e.centerX(), animationLayout.f199982e.centerY());
            } else if (f17 > 1.0f) {
                matrix.setScale(1.0f, ((f18 * fFloatValue) / f19) + (1.0f - fFloatValue), animationLayout.f199982e.centerX(), animationLayout.f199982e.centerY());
            }
            matrix.mapRect(animationLayout.f199981d, new RectF(animationLayout.f199982e));
            animationLayout.invalidate();
        }
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f352382i;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }
}
