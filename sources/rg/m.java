package rg;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f345340d;

    /* renamed from: e */
    public final /* synthetic */ Animator f345341e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, Animator animator) {
        super(0);
        this.f345340d = pVar;
        this.f345341e = animator;
    }

    @Override // di5.a
    public Object invoke() {
        this.f345340d.f345363d.onAnimationEnd(this.f345341e);
        return oh5.f0.f319900a;
    }
}
