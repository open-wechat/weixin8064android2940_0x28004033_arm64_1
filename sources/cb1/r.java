package cb1;

import android.animation.Animator;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f21652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar) {
        super(0);
        this.f21652d = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = this.f21652d.f21691i;
        if (u0Var == null) {
            kotlin.jvm.internal.o.o("blinkWrapper");
            throw null;
        }
        Animator animator = u0Var.f21680f;
        if (animator != null) {
            animator.pause();
        }
        return oh5.f0.f319900a;
    }
}
