package go3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public final class t2 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ boolean f255043d;

    /* renamed from: e */
    public final /* synthetic */ v2 f255044e;

    public t2(boolean z16, v2 v2Var) {
        this.f255043d = z16;
        this.f255044e = v2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        v2 v2Var = this.f255044e;
        s2 s2Var = v2Var.f255061c;
        boolean z16 = this.f255043d;
        if (s2Var != null) {
            s2Var.d(z16);
        }
        if (!z16) {
            s2 s2Var2 = v2Var.f255061c;
            if (s2Var2 != null) {
                s2Var2.a();
                return;
            }
            return;
        }
        v2Var.f255063e = true;
        de5.c cVar = v2Var.f255062d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        u2 u2Var = new u2(v2Var);
        long j16 = v2Var.f255060b;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        v2Var.f255062d = t0Var.z(u2Var, j16, false);
        v2Var.f255063e = false;
    }
}
