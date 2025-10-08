package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class x3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f164432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f164434f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f164435g;

    public x3(View view, int i16, int i17, int i18) {
        this.f164432d = view;
        this.f164433e = i16;
        this.f164434f = i17;
        this.f164435g = i18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View view = this.f164432d;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(new w3(this.f164433e, this.f164434f, animatedFraction, this.f164435g));
    }
}
