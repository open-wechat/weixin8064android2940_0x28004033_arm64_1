package qt2;

import android.view.animation.Animation;

/* loaded from: classes10.dex */
public class w4 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x4 f340077a;

    public w4(x4 x4Var) {
        this.f340077a = x4Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        int i16;
        int i17;
        x4 x4Var = this.f340077a;
        b5 b5Var = x4Var.f340087d;
        st2.a0.r(b5Var.f339744h, b5Var.f339749p, b5Var.f339750q);
        b5 b5Var2 = x4Var.f340087d;
        a5 a5Var = b5Var2.f339745i;
        if (a5Var != null) {
            int i18 = x4Var.f340086c;
            int i19 = b5Var2.f339749p;
            if (i18 > i19 && i18 <= (i17 = b5Var2.f339750q)) {
                ((s3) a5Var).b(i19, i17, i18 - 1);
                return;
            }
            if (i18 < i19 && i18 >= (i16 = b5Var2.f339750q)) {
                ((s3) a5Var).b(i19, i16, i18 + 1);
            } else if (i19 != i18) {
                ((s3) a5Var).b(i19, b5Var2.f339750q, i18);
            } else {
                int i26 = b5Var2.f339750q;
                ((s3) a5Var).b(i19, i26, i26);
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
