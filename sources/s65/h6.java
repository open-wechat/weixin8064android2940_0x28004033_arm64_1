package s65;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class h6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f352497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f352498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f352499f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f352500g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f352501h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f352502i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f352503m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f352504n;

    public h6(View view, float f16, float f17, float f18, float f19, float f26, View view2, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f352497d = view;
        this.f352498e = f16;
        this.f352499f = f17;
        this.f352500g = f18;
        this.f352501h = f19;
        this.f352502i = f26;
        this.f352503m = view2;
        this.f352504n = animatorUpdateListener;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f16 = 1.0f - fFloatValue;
        float f17 = (this.f352498e - this.f352499f) * f16;
        View view = this.f352497d;
        view.setTranslationX(f17);
        view.setTranslationY((this.f352500g - this.f352501h) * f16);
        float f18 = (this.f352502i * f16) + fFloatValue;
        if (f18 > 0.0f) {
            try {
                view.setScaleX(f18);
                view.setScaleY(f18);
            } catch (Throwable unused) {
            }
        }
        View view2 = this.f352503m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/view/ViewAnimHelper$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/view/ViewAnimHelper$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f352504n;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }
}
