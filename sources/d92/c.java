package d92;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f209190d;

    public c(g gVar) {
        this.f209190d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f209190d.f209208o = ((Float) animatedValue).floatValue();
    }
}
