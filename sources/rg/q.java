package rg;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f345370d;

    /* renamed from: e */
    public final /* synthetic */ ValueAnimator f345371e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, ValueAnimator valueAnimator) {
        super(0);
        this.f345370d = rVar;
        this.f345371e = valueAnimator;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345370d.f345380d.onAnimationUpdate(this.f345371e);
        return oh5.f0.f319900a;
    }
}
