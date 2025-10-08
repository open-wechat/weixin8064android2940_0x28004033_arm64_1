package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285654d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        super(0);
        this.f285654d = mPWebSearchHomeHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285654d;
        float f16 = mPWebSearchHomeHalfScreen.E;
        if (f16 <= 0.0f) {
            w65.d dVarD0 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
            if (dVarD0 != null) {
                dVarD0.a(1.0f);
            }
            w65.d dVarD02 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
            if (dVarD02 != null) {
                dVarD02.c(false, false, 0);
            }
            w65.d dVarD03 = MPWebSearchHomeHalfScreen.d0(mPWebSearchHomeHalfScreen);
            if (dVarD03 != null) {
                dVarD03.b();
            }
            di5.a aVar = mPWebSearchHomeHalfScreen.f195648e.f295157f;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            g0 g0Var = new g0(mPWebSearchHomeHalfScreen);
            f0 f0Var = new f0(mPWebSearchHomeHalfScreen, valueAnimatorOfFloat, g0Var);
            valueAnimatorOfFloat.addUpdateListener(g0Var);
            valueAnimatorOfFloat.addListener(f0Var);
            valueAnimatorOfFloat.start();
        }
        return oh5.f0.f319900a;
    }
}
