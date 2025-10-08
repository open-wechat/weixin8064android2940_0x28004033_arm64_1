package s65;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: classes3.dex */
public class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final Matrix f352328d = new Matrix();

    /* renamed from: e */
    public final /* synthetic */ float f352329e;

    /* renamed from: f */
    public final /* synthetic */ float f352330f;

    /* renamed from: g */
    public final /* synthetic */ float f352331g;

    /* renamed from: h */
    public final /* synthetic */ float f352332h;

    /* renamed from: i */
    public final /* synthetic */ b f352333i;

    public a(b bVar, float f16, float f17, float f18, float f19) {
        this.f352333i = bVar;
        this.f352329e = f16;
        this.f352330f = f17;
        this.f352331g = f18;
        this.f352332h = f19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f16 = this.f352329e;
        float f17 = this.f352331g;
        float f18 = this.f352330f;
        Matrix matrix = this.f352328d;
        b bVar = this.f352333i;
        if (f16 > 1.0f) {
            float f19 = 1.0f - fFloatValue;
            if (f18 + f19 != 0.0f) {
                matrix.setScale(((fFloatValue * f17) / f18) + f19, 1.0f, bVar.f352348i.f199982e.centerX(), bVar.f352348i.f199982e.centerY());
            }
        } else if (this.f352332h > 1.0f) {
            float f26 = 1.0f - fFloatValue;
            if (f17 + f26 != 0.0f) {
                matrix.setScale(1.0f, ((fFloatValue * f18) / f17) + f26, bVar.f352348i.f199982e.centerX(), bVar.f352348i.f199982e.centerY());
            }
        }
        matrix.mapRect(bVar.f352348i.f199981d, new RectF(bVar.f352348i.f199982e));
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = bVar.f352347h;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
        bVar.f352348i.invalidate();
    }
}
