package k55;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.Magnifier;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Magnifier f286445a;

    /* renamed from: b, reason: collision with root package name */
    public final ValueAnimator f286446b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f286447c;

    /* renamed from: d, reason: collision with root package name */
    public float f286448d;

    /* renamed from: e, reason: collision with root package name */
    public float f286449e;

    /* renamed from: f, reason: collision with root package name */
    public float f286450f;

    /* renamed from: g, reason: collision with root package name */
    public float f286451g;

    /* renamed from: h, reason: collision with root package name */
    public float f286452h;

    /* renamed from: i, reason: collision with root package name */
    public float f286453i;

    public f(Magnifier mMagnifier) {
        kotlin.jvm.internal.o.g(mMagnifier, "mMagnifier");
        this.f286445a = mMagnifier;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        kotlin.jvm.internal.o.f(valueAnimatorOfFloat, "ofFloat(...)");
        this.f286446b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new e(this));
    }
}
