package rg;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f345332d;

    /* renamed from: e */
    public final /* synthetic */ Animator f345333e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Animator animator) {
        super(0);
        this.f345332d = pVar;
        this.f345333e = animator;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345332d.f345363d.onAnimationCancel(this.f345333e);
        return oh5.f0.f319900a;
    }
}
