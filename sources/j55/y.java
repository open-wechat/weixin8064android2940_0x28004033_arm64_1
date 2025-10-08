package j55;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class y implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public int f277405d;

    /* renamed from: e, reason: collision with root package name */
    public int f277406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277407f;

    public y(CropLayout cropLayout) {
        this.f277407f = cropLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue("transX");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        Object animatedValue2 = it.getAnimatedValue("transY");
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) animatedValue2).intValue();
        this.f277407f.K(iIntValue - this.f277405d, iIntValue2 - this.f277406e);
        this.f277405d = iIntValue;
        this.f277406e = iIntValue2;
    }
}
