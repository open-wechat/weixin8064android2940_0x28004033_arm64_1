package fo3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.scanner.ui.widget.BaseScrollTabView;

/* loaded from: classes12.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f232364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f232365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseScrollTabView f232366f;

    public b(float f16, float f17, BaseScrollTabView baseScrollTabView) {
        this.f232364d = f16;
        this.f232365e = f17;
        this.f232366f = baseScrollTabView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = this.f232365e;
        float f17 = this.f232364d;
        float f18 = f17 + ((f16 - f17) * fFloatValue);
        BaseScrollTabView baseScrollTabView = this.f232366f;
        baseScrollTabView.d(f18, baseScrollTabView.D);
    }
}
