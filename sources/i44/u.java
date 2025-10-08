package i44;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class u extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h3 f266841d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f266842e;

    /* renamed from: f */
    public final /* synthetic */ View f266843f;

    /* renamed from: g */
    public final /* synthetic */ b0 f266844g;

    public u(b0 b0Var, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f266844g = b0Var;
        this.f266841d = h3Var;
        this.f266842e = viewPropertyAnimator;
        this.f266843f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f266842e.setListener(null);
        View view = this.f266843f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        b0 b0Var = this.f266844g;
        h3 h3Var = this.f266841d;
        b0Var.y(h3Var);
        b0Var.f266757q.remove(h3Var);
        b0Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f266844g.C(this.f266841d);
    }
}
