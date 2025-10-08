package uj;

import android.animation.ValueAnimator;
import gk.g0;

/* loaded from: classes13.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f373360d;

    public g(i iVar) {
        this.f373360d = iVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue("deltaY");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Object animatedValue2 = animation.getAnimatedValue("deltaX");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue2).floatValue();
        Object animatedValue3 = animation.getAnimatedValue("scaleX");
        kotlin.jvm.internal.o.e(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue3 = ((Float) animatedValue3).floatValue();
        Object animatedValue4 = animation.getAnimatedValue("scaleY");
        kotlin.jvm.internal.o.e(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
        ((Float) animatedValue4).floatValue();
        Object animatedValue5 = animation.getAnimatedValue("rotation");
        kotlin.jvm.internal.o.e(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue4 = ((Float) animatedValue5).floatValue();
        i iVar = this.f373360d;
        float f16 = iVar.f373366g;
        g0 g0Var = iVar.f373362c;
        float f17 = fFloatValue2 - iVar.f373367h;
        float f18 = fFloatValue - f16;
        int i16 = (int) fFloatValue4;
        gf0.f fVarL = g0Var.L(iVar.f373364e);
        if (fVarL != null) {
            fVarL.A(f17, f18, fFloatValue3, i16);
            g0Var.q();
        }
        iVar.f373366g = fFloatValue;
        iVar.f373367h = fFloatValue2;
    }
}
