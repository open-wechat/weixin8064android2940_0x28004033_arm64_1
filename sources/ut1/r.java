package ut1;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f375608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f375609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f375610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f375611g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f375612h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f375613i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f375614m;

    public r(FrameLayout.LayoutParams layoutParams, int i16, int i17, int i18, int i19, t tVar, View view) {
        this.f375608d = layoutParams;
        this.f375609e = i16;
        this.f375610f = i17;
        this.f375611g = i18;
        this.f375612h = i19;
        this.f375613i = tVar;
        this.f375614m = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = (int) (this.f375609e + ((this.f375610f - r0) * fFloatValue));
        FrameLayout.LayoutParams layoutParams = this.f375608d;
        layoutParams.leftMargin = i16;
        int i17 = (int) (this.f375611g + ((this.f375612h - r2) * fFloatValue));
        layoutParams.topMargin = i17;
        this.f375613i.f375621d.offsetTo(i16, i17);
        this.f375614m.requestLayout();
    }
}
