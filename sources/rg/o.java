package rg;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f345355d;

    /* renamed from: e */
    public final /* synthetic */ Animator f345356e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Animator animator) {
        super(0);
        this.f345355d = pVar;
        this.f345356e = animator;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345355d.f345363d.onAnimationStart(this.f345356e);
        return oh5.f0.f319900a;
    }
}
