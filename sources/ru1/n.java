package ru1;

import android.animation.ValueAnimator;
import android.graphics.Rect;

/* loaded from: classes2.dex */
public final class n implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f349667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f349668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f349669f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f349670g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f349671h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f349672i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f349673m;

    public n(Rect rect, Rect rect2, int i16, int i17, int i18, int i19, di5.a aVar) {
        this.f349667d = rect;
        this.f349668e = rect2;
        this.f349669f = i16;
        this.f349670g = i17;
        this.f349671h = i18;
        this.f349672i = i19;
        this.f349673m = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Rect rect = this.f349668e;
        this.f349667d.set((int) (rect.left + (this.f349669f * fFloatValue)), (int) (rect.top + (this.f349670g * fFloatValue)), (int) (rect.right + (this.f349671h * fFloatValue)), (int) (rect.bottom + (this.f349672i * fFloatValue)));
        this.f349673m.invoke();
    }
}
