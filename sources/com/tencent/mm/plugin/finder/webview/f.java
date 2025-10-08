package com.tencent.mm.plugin.finder.webview;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public final class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseBoxDialogView f128666d;

    public f(BaseBoxDialogView baseBoxDialogView, float f16, float f17) {
        this.f128666d = baseBoxDialogView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f128666d;
        View view = baseBoxDialogView.f128592m;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        float translationY = view.getTranslationY();
        LinearLayout linearLayout = baseBoxDialogView.f128595p;
        if (linearLayout != null) {
            linearLayout.setTranslationY(translationY - 0);
        }
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        baseBoxDialogView.setBackgroundTranslationY((((Float) animatedValue).floatValue() * 0.0f) + 0.0f);
    }
}
