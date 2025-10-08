package d92;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f209191d;

    public d(g gVar) {
        this.f209191d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f209191d.f209209p = ((Float) animatedValue).floatValue();
    }
}
