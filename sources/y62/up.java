package y62;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class up implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f431925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int[] f431926e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int[] f431927f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ er f431928g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f431929h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f431930i;

    public up(ViewGroup viewGroup, int[] iArr, int[] iArr2, er erVar, int i16, int i17) {
        this.f431925d = viewGroup;
        this.f431926e = iArr;
        this.f431927f = iArr2;
        this.f431928g = erVar;
        this.f431929h = i16;
        this.f431930i = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        int[] iArr;
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ViewGroup viewGroup = this.f431925d;
        if (viewGroup != null) {
            ViewGroup viewGroup2 = this.f431928g.f430556J;
            if (this.f431926e != null && (iArr = this.f431927f) != null && viewGroup2 != null) {
                float f16 = 1 - fFloatValue;
                viewGroup.setTranslationX((((r2[0] + (viewGroup2.getWidth() / 2)) - iArr[0]) - (this.f431929h / 2)) * f16);
                viewGroup.setTranslationY(-(f16 * (((iArr[1] + (this.f431930i / 2)) - r2[1]) - (viewGroup2.getHeight() / 2))));
            }
            viewGroup.setScaleX(fFloatValue);
            viewGroup.setScaleY(fFloatValue);
            viewGroup.setAlpha(fFloatValue);
            viewGroup.requestLayout();
        }
    }
}
