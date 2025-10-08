package uw0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class l1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376336d;

    public l1(p1 p1Var) {
        this.f376336d = p1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        p1 p1Var = this.f376336d;
        Integer num = p1Var.G;
        if (num != null) {
            View viewFindViewById = p1Var.f376365t.findViewById(num.intValue());
            if (viewFindViewById != null) {
                ((LinearLayout) p1Var.f376365t.findViewById(R.id.cg7)).removeView(viewFindViewById);
            }
        }
        qd1.a.a(p1Var.f376355g);
    }
}
