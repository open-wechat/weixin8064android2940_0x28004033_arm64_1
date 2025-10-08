package d82;

import android.animation.ValueAnimator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ s f208992d;

    /* renamed from: e */
    public final /* synthetic */ float f208993e;

    /* renamed from: f */
    public final /* synthetic */ float f208994f;

    public h(s sVar, float f16, float f17) {
        this.f208992d = sVar;
        this.f208993e = f16;
        this.f208994f = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        s sVar = this.f208992d;
        y72.q qVar = sVar.f209013v;
        if (qVar != null) {
            if (g82.a.f236748a.g(sVar.b())) {
                qVar.setScaleX(1.0f - (fFloatValue * (1.0f - this.f208993e)));
            } else {
                qVar.setScaleY(1.0f - (fFloatValue * (1.0f - this.f208994f)));
            }
            m2.j(sVar.f13022e, "addTransition maskView scaleX = " + qVar.getScaleX() + " scaleY = " + qVar.getScaleY(), null);
        }
    }
}
