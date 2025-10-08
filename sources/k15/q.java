package k15;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;

/* loaded from: classes9.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CircleToSearchHalfScreen f285691d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285691d = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        CircleToSearchHalfScreen circleToSearchHalfScreen = this.f285691d;
        float f16 = circleToSearchHalfScreen.F;
        if (f16 <= 0.0f) {
            w65.d dVarD0 = CircleToSearchHalfScreen.d0(circleToSearchHalfScreen);
            if (dVarD0 != null) {
                dVarD0.a(1.0f);
            }
            w65.d dVarD02 = CircleToSearchHalfScreen.d0(circleToSearchHalfScreen);
            if (dVarD02 != null) {
                dVarD02.c(false, false, 0);
            }
            w65.d dVarD03 = CircleToSearchHalfScreen.d0(circleToSearchHalfScreen);
            if (dVarD03 != null) {
                dVarD03.b();
            }
            di5.a aVar = circleToSearchHalfScreen.f195648e.f295157f;
            if (aVar != null) {
                aVar.invoke();
            }
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            p pVar = new p(circleToSearchHalfScreen);
            o oVar = new o(circleToSearchHalfScreen, valueAnimatorOfFloat, pVar);
            valueAnimatorOfFloat.addUpdateListener(pVar);
            valueAnimatorOfFloat.addListener(oVar);
            valueAnimatorOfFloat.start();
        }
        return oh5.f0.f319900a;
    }
}
