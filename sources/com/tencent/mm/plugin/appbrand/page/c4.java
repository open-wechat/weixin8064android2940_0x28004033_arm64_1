package com.tencent.mm.plugin.appbrand.page;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public class c4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd f81415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f81416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f81417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g3 f81418g;

    public c4(g3 g3Var, qd qdVar, u2 u2Var, u2 u2Var2) {
        this.f81418g = g3Var;
        this.f81415d = qdVar;
        this.f81416e = u2Var;
        this.f81417f = u2Var2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f81418g.n(this.f81415d, this.f81416e, this.f81417f, (int) (valueAnimator.getAnimatedFraction() * 100.0f));
    }
}
