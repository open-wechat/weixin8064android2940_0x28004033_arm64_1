package rg;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f345351d;

    /* renamed from: e */
    public final /* synthetic */ Animator f345352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, Animator animator) {
        super(0);
        this.f345351d = pVar;
        this.f345352e = animator;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345351d.f345363d.onAnimationRepeat(this.f345352e);
        return oh5.f0.f319900a;
    }
}
