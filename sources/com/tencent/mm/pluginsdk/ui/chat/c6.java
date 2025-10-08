package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final class c6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n7 f179921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f179922e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f179923f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f179924g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f179925h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f179926i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f179927m;

    public c6(n7 n7Var, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17) {
        this.f179921d = n7Var;
        this.f179922e = i16;
        this.f179923f = i17;
        this.f179924g = i18;
        this.f179925h = i19;
        this.f179926i = i26;
        this.f179927m = i27;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f179921d.h().setOutlineProvider(new b6(this.f179922e, it.getAnimatedFraction(), this.f179923f, this.f179924g, this.f179925h, this.f179926i, this.f179927m, 0.0f, 0.5f, this.f179921d));
    }
}
