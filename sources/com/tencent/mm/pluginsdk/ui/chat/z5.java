package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class z5 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f180357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f180358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f180359f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f180360g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f180361h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f180362i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f180363m;

    public z5(n7 n7Var, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17) {
        this.f180357d = n7Var;
        this.f180358e = i16;
        this.f180359f = i17;
        this.f180360g = i18;
        this.f180361h = i19;
        this.f180362i = i26;
        this.f180363m = i27;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f180357d.h().setOutlineProvider(new y5(this.f180358e, it.getAnimatedFraction(), this.f180359f, this.f180360g, this.f180361h, this.f180362i, this.f180363m, 0.5f, 0.0f, this.f180357d));
    }
}
