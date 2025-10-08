package b43;

import android.animation.ValueAnimator;
import android.webkit.WebView;

/* loaded from: classes6.dex */
public final class t implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f11910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f11911e;

    public t(WebView webView, z zVar) {
        this.f11910d = webView;
        this.f11911e = zVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue() * this.f11911e.e();
        WebView webView = this.f11910d;
        webView.setTranslationY(fFloatValue);
        webView.requestLayout();
    }
}
