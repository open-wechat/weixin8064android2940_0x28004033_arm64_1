package cb1;

import android.animation.Animator;

/* loaded from: classes3.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Animator f21562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Animator animator) {
        super(0);
        this.f21562d = animator;
    }

    @Override // di5.a
    public Object invoke() {
        this.f21562d.cancel();
        return oh5.f0.f319900a;
    }
}
