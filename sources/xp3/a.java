package xp3;

import android.animation.ValueAnimator;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ b f425847d;

    public a(b bVar) {
        this.f425847d = bVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        b bVar = this.f425847d;
        bVar.f425851g = fFloatValue;
        bVar.invalidateSelf();
    }
}
