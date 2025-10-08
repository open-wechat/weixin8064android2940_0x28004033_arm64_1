package com.tencent.mm.plugin.finder.webview;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseBoxDialogView f128645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f128646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f128647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f128648g;

    public b(BaseBoxDialogView baseBoxDialogView, boolean z16, float f16, float f17, float f18) {
        this.f128645d = baseBoxDialogView;
        this.f128646e = z16;
        this.f128647f = f16;
        this.f128648g = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = BaseBoxDialogView.f128584x0;
        BaseBoxDialogView baseBoxDialogView = this.f128645d;
        View view = baseBoxDialogView.f128592m;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        view.setTranslationY(fFloatValue);
        LinearLayout linearLayout = baseBoxDialogView.f128595p;
        if (linearLayout != null) {
            linearLayout.setTranslationY(fFloatValue - 0);
        }
        float f16 = (this.f128646e ? baseBoxDialogView.W : baseBoxDialogView.V).f128624b;
        baseBoxDialogView.getClass();
        float f17 = this.f128647f;
        baseBoxDialogView.setBackgroundTranslationY(0.0f + ((((fFloatValue - f17) * 1.0f) / (this.f128648g - f17)) * (f16 - 0.0f)));
    }
}
