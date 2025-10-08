package e55;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.Magnifier;

/* loaded from: classes12.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final Magnifier f218906a;

    /* renamed from: b, reason: collision with root package name */
    public final ValueAnimator f218907b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f218908c;

    /* renamed from: d, reason: collision with root package name */
    public float f218909d;

    /* renamed from: e, reason: collision with root package name */
    public float f218910e;

    /* renamed from: f, reason: collision with root package name */
    public float f218911f;

    /* renamed from: g, reason: collision with root package name */
    public float f218912g;

    /* renamed from: h, reason: collision with root package name */
    public float f218913h;

    /* renamed from: i, reason: collision with root package name */
    public float f218914i;

    public y(Magnifier magnifier, k kVar) {
        this.f218906a = magnifier;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f218907b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new x(this));
    }
}
