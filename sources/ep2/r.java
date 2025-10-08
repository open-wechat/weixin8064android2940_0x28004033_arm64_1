package ep2;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.finder.webview.ad.ScrollFrameLayout;

/* loaded from: classes6.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScrollFrameLayout f223001d;

    public r(ScrollFrameLayout scrollFrameLayout) {
        this.f223001d = scrollFrameLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f223001d.g(((Float) animatedValue).floatValue());
    }
}
