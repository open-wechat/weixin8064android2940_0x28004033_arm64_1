package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes10.dex */
public final class u3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f164371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f164373f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164374g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f164375h;

    public u3(View view, int i16, int i17, TextStatusCardFeedsActivity textStatusCardFeedsActivity, int i18) {
        this.f164371d = view;
        this.f164372e = i16;
        this.f164373f = i17;
        this.f164374g = textStatusCardFeedsActivity;
        this.f164375h = i18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View view = this.f164371d;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(new t3(this.f164372e, this.f164373f, animatedFraction, this.f164374g, this.f164375h));
    }
}
