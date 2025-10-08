package k55;

import android.animation.ValueAnimator;
import android.os.Build;

/* loaded from: classes12.dex */
public final class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ f f286443d;

    public e(f fVar) {
        this.f286443d = fVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        f fVar = this.f286443d;
        float f16 = fVar.f286448d;
        fVar.f286450f = f16 + ((fVar.f286452h - f16) * animation.getAnimatedFraction());
        float f17 = fVar.f286449e;
        fVar.f286451g = f17 + ((fVar.f286453i - f17) * animation.getAnimatedFraction());
        if (Build.VERSION.SDK_INT >= 28) {
            fVar.f286445a.show(fVar.f286450f, fVar.f286451g);
        }
    }
}
