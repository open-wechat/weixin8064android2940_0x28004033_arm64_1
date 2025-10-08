package d92;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f209189d;

    public b(g gVar) {
        this.f209189d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f209189d.f209211r = ((Float) animatedValue).floatValue();
    }
}
