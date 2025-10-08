package eq4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class n implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f223211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f223212e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f223213f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f223214g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f223215h;

    public n(int i16, int i17, int i18, int i19, View view) {
        this.f223211d = i16;
        this.f223212e = i17;
        this.f223213f = i18;
        this.f223214g = i19;
        this.f223215h = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = (int) (this.f223211d + ((this.f223212e - r0) * fFloatValue));
        int i17 = (int) (this.f223213f + ((this.f223214g - r1) * fFloatValue));
        View view = this.f223215h;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i16;
        layoutParams.height = i17;
        view.setLayoutParams(layoutParams);
    }
}
