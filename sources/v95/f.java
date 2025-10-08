package v95;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f380495d;

    /* renamed from: e */
    public final /* synthetic */ g f380496e;

    public f(g gVar, int i16) {
        this.f380496e = gVar;
        this.f380495d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        g gVar = this.f380496e;
        if (gVar.f380498e.B != null) {
            gVar.f380498e.B.g4(this.f380495d - ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }
}
