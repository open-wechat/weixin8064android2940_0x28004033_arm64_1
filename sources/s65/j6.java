package s65;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class j6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f352527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f352528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f352529f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f352530g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f352531h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f352532i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f352533m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f352534n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f352535o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f352536p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ View f352537q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f352538r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener f352539s;

    public j6(View view, float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, View view2, float f37, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f352527d = view;
        this.f352528e = f16;
        this.f352529f = f17;
        this.f352530g = f18;
        this.f352531h = f19;
        this.f352532i = f26;
        this.f352533m = f27;
        this.f352534n = f28;
        this.f352535o = f29;
        this.f352536p = f36;
        this.f352537q = view2;
        this.f352538r = f37;
        this.f352539s = animatorUpdateListener;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f16 = this.f352528e + ((this.f352529f - this.f352530g) * fFloatValue);
        View view = this.f352527d;
        view.setTranslationX(f16);
        view.setTranslationY(this.f352531h + ((this.f352532i - this.f352533m) * fFloatValue));
        float f17 = this.f352535o;
        float f18 = this.f352534n;
        view.setScaleX(f18 + (((f17 * f18) - f18) * fFloatValue));
        float f19 = this.f352536p;
        view.setScaleY(f19 + (((f17 * f19) - f19) * fFloatValue));
        View view2 = this.f352537q;
        float f26 = (1.0f - fFloatValue) * this.f352538r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f26));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/view/ViewAnimHelper$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/view/ViewAnimHelper$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f352539s;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }
}
