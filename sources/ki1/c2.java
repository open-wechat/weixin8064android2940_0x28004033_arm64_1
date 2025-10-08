package ki1;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class c2 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ h3 f289700d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f289701e;

    /* renamed from: f */
    public final /* synthetic */ View f289702f;

    /* renamed from: g */
    public final /* synthetic */ k2 f289703g;

    public c2(k2 k2Var, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f289703g = k2Var;
        this.f289700d = h3Var;
        this.f289701e = viewPropertyAnimator;
        this.f289702f = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f289701e.setListener(null);
        View view = this.f289702f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        k2 k2Var = this.f289703g;
        h3 h3Var = this.f289700d;
        k2Var.y(h3Var);
        k2Var.f289797q.remove(h3Var);
        k2Var.E();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f289703g.C(this.f289700d);
    }
}
