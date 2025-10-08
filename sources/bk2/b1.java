package bk2;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;

/* loaded from: classes3.dex */
public final class b1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f16672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f16673e;

    public b1(n1 n1Var, kotlin.jvm.internal.f0 f0Var) {
        this.f16672d = n1Var;
        this.f16673e = f0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        ek2.a0 a0Var;
        kotlin.jvm.internal.o.g(it, "it");
        n1 n1Var = this.f16672d;
        u1 u1Var = (u1) n1Var.W0(u1.class);
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = (u1Var == null || (a0Var = u1Var.f16795q) == null) ? null : a0Var.f221889a;
        if (finderLiveThumbPlayerProxy != null) {
            Object animatedValue = it.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            finderLiveThumbPlayerProxy.setAlpha(1 - ((Float) animatedValue).floatValue());
        }
        int i16 = this.f16673e.f292775d;
        Object animatedValue2 = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        int iFloatValue = i16 - ((int) (i16 * ((Float) animatedValue2).floatValue()));
        Object value = ((oh5.n) n1Var.f16752u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText(String.valueOf(iFloatValue));
    }
}
