package uj;

import android.animation.ValueAnimator;
import gk.z;

/* loaded from: classes13.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f373353d;

    public d(e eVar) {
        this.f373353d = eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue("rotation");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        e eVar = this.f373353d;
        z zVar = eVar.f373354c;
        int i16 = (int) fFloatValue;
        gf0.f fVarL = zVar.L(eVar.f373356e);
        if (fVarL != null) {
            fVarL.A(0.0f, 0.0f, 0.0f, i16);
            zVar.q();
        }
    }
}
