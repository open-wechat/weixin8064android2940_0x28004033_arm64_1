package bk2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f16686d;

    public e1(n1 n1Var) {
        this.f16686d = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1 n1Var = this.f16686d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(n1Var.w1(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(n1Var.v1(), "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(n1Var.u1(), "alpha", 0.0f, 1.0f);
        n1Var.u1().setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.addListener(new d1(n1Var));
        animatorSet.start();
        m2.j(n1Var.f16747p, "start title fade animator!", null);
    }
}
