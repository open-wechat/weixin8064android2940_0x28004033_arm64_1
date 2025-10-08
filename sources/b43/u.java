package b43;

import android.animation.ValueAnimator;
import android.webkit.WebView;

/* loaded from: classes6.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f11913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f11914e;

    public u(WebView webView, z zVar) {
        this.f11913d = webView;
        this.f11914e = zVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        boolean z16 = ((Float) animatedValue).floatValue() == 1.0f;
        WebView webView = this.f11913d;
        if (z16) {
            webView.setVisibility(8);
            return;
        }
        Object animatedValue2 = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        webView.setTranslationY(((Float) animatedValue2).floatValue() * this.f11914e.e());
        webView.requestLayout();
    }
}
