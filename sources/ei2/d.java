package ei2;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes2.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f221541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f221542e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f221543f;

    public d(View view, int i16, int i17) {
        this.f221541d = view;
        this.f221542e = i16;
        this.f221543f = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View view = this.f221541d;
        view.getLayoutParams().width = (int) (this.f221542e + ((this.f221543f - r2) * animatedFraction));
        view.requestLayout();
    }
}
