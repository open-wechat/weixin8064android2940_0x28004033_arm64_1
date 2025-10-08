package j55;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public float f277386d;

    /* renamed from: e, reason: collision with root package name */
    public float f277387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277388f;

    public p(CropLayout cropLayout) {
        this.f277388f = cropLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue("transX");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Object animatedValue2 = it.getAnimatedValue("transY");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue2 = ((Float) animatedValue2).floatValue();
        this.f277388f.A(this.f277386d - fFloatValue, this.f277387e - fFloatValue2, 1);
        this.f277386d = fFloatValue;
        this.f277387e = fFloatValue2;
    }
}
