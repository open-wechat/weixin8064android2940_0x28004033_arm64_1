package k15;

import android.animation.ValueAnimator;
import android.content.DialogInterface;
import com.tencent.mm.ui.halfscreen.custom.MPWebSearchHomeHalfScreen;

/* loaded from: classes9.dex */
public final class v0 implements DialogInterface.OnShowListener {

    /* renamed from: d */
    public final /* synthetic */ MPWebSearchHomeHalfScreen f285704d;

    public v0(MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen) {
        this.f285704d = mPWebSearchHomeHalfScreen;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        MPWebSearchHomeHalfScreen mPWebSearchHomeHalfScreen = this.f285704d;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, ((Number) ((oh5.n) mPWebSearchHomeHalfScreen.f195679v).getValue()).floatValue());
        valueAnimatorOfFloat.setDuration(300L);
        u0 u0Var = new u0(mPWebSearchHomeHalfScreen);
        t0 t0Var = new t0(mPWebSearchHomeHalfScreen, valueAnimatorOfFloat, u0Var);
        valueAnimatorOfFloat.addUpdateListener(u0Var);
        valueAnimatorOfFloat.addListener(t0Var);
        valueAnimatorOfFloat.start();
    }
}
