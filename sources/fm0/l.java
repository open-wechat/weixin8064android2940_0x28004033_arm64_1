package fm0;

import android.animation.ValueAnimator;
import com.tencent.mm.media.camera.view.control.ImproveCameraFocusView;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveCameraFocusView f231636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f231637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f231638f;

    public l(ImproveCameraFocusView improveCameraFocusView, float f16, float f17) {
        this.f231636d = improveCameraFocusView;
        this.f231637e = f16;
        this.f231638f = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = this.f231637e + (this.f231638f * ((Float) animatedValue).floatValue());
        ImproveCameraFocusView improveCameraFocusView = this.f231636d;
        improveCameraFocusView.f64919v = fFloatValue;
        Thread.currentThread().getName();
        improveCameraFocusView.postInvalidate();
    }
}
