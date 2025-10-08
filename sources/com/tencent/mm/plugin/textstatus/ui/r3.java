package com.tencent.mm.plugin.textstatus.ui;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class r3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f164288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f164290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f164291g;

    public r3(View view, int i16, int i17, int i18) {
        this.f164288d = view;
        this.f164289e = i16;
        this.f164290f = i17;
        this.f164291g = i18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View view = this.f164288d;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(new q3(this.f164289e, this.f164290f, animatedFraction, this.f164291g));
    }
}
