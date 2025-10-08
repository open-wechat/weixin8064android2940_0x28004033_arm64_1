package he2;

import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x0 f260895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(x0 x0Var) {
        super(0);
        this.f260895d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        x0 x0Var = this.f260895d;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(x0Var.f260911a, "translationX", -500.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new t0(x0Var));
        return objectAnimatorOfFloat;
    }
}
