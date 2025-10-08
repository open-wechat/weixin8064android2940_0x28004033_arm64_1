package rv2;

import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes6.dex */
public class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f349931d;

    public q2(w2 w2Var) {
        this.f349931d = w2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d2 d2Var = this.f349931d.f350008h;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(d2Var.f172614g, "translationY", 0.0f, d2Var.getStayHeight());
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addUpdateListener(new b2(d2Var));
        d2Var.e();
    }
}
