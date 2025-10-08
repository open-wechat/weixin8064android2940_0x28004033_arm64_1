package d82;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ s f208995d;

    public i(s sVar) {
        this.f208995d = sVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        s sVar = this.f208995d;
        int iWidth = sVar.q().width() - ((int) ((sVar.q().width() - sVar.s().width()) * fFloatValue));
        int iHeight = sVar.q().height() - ((int) (fFloatValue * (sVar.q().height() - sVar.s().height())));
        y72.q qVar = sVar.f209013v;
        if (qVar != null) {
            qVar.a(iWidth, iHeight);
        }
    }
}
