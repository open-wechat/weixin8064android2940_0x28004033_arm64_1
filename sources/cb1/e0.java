package cb1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;

/* loaded from: classes8.dex */
public final class e0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseAppBrandSingleCloseCapsuleBar f21523d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f21524e;

    public e0(BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBar, i0 i0Var) {
        this.f21523d = baseAppBrandSingleCloseCapsuleBar;
        this.f21524e = i0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        float fIntValue = ((Integer) animatedValue).intValue() / 255;
        this.f21523d.e(fIntValue);
        i0 i0Var = this.f21524e;
        if (i0Var != null) {
            i0Var.a(fIntValue);
        }
    }
}
