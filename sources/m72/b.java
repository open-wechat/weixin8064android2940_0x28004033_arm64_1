package m72;

import android.animation.ValueAnimator;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f303004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f303005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f303006f;

    public b(float f16, float f17, MMPAGView mMPAGView) {
        this.f303004d = f16;
        this.f303005e = f17;
        this.f303006f = mMPAGView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        float f16 = this.f303004d;
        float f17 = this.f303005e;
        this.f303006f.setTranslationY(f17 + ((f16 - f17) * it.getAnimatedFraction()));
    }
}
