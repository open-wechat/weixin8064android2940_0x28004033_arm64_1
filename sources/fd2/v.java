package fd2;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.view.KeyEvent;
import android.widget.TextView;
import n5.m1;

/* loaded from: classes3.dex */
public final class v implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f227915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArgbEvaluator f227916e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f227917f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Integer f227918g;

    public v(m1 m1Var, ArgbEvaluator argbEvaluator, Integer num, Integer num2) {
        this.f227915d = m1Var;
        this.f227916e = argbEvaluator;
        this.f227917f = num;
        this.f227918g = num2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        m1 m1Var = this.f227915d;
        KeyEvent.Callback callback = m1Var != null ? m1Var.f308818b : null;
        TextView textView = callback instanceof TextView ? (TextView) callback : null;
        if (textView != null) {
            Object animatedValue = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            Object objEvaluate = this.f227916e.evaluate(((Float) animatedValue).floatValue(), this.f227917f, this.f227918g);
            kotlin.jvm.internal.o.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            textView.setTextColor(((Integer) objEvaluate).intValue());
        }
    }
}
