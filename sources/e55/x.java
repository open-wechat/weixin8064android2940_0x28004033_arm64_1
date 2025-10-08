package e55;

import android.animation.ValueAnimator;
import android.os.Build;

/* loaded from: classes12.dex */
public class x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ y f218904d;

    public x(y yVar) {
        this.f218904d = yVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        y yVar = this.f218904d;
        float f16 = yVar.f218909d;
        yVar.f218911f = f16 + ((yVar.f218913h - f16) * valueAnimator.getAnimatedFraction());
        float f17 = yVar.f218910e;
        yVar.f218912g = f17 + ((yVar.f218914i - f17) * valueAnimator.getAnimatedFraction());
        if (Build.VERSION.SDK_INT >= 28) {
            yVar.f218906a.show(yVar.f218911f, yVar.f218912g);
        }
    }
}
