package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class g2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f289738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f289739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f289740f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k2 f289741g;

    public g2(k2 k2Var, h2 h2Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f289741g = k2Var;
        this.f289738d = h2Var;
        this.f289739e = viewPropertyAnimator;
        this.f289740f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f289739e.setListener(null);
        View view = this.f289740f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f289740f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        h2 h2Var = this.f289738d;
        h3 h3Var = h2Var.f289746b;
        k2 k2Var = this.f289741g;
        k2Var.h(h3Var);
        k2Var.f289798r.remove(h2Var.f289746b);
        k2Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f289738d.f289746b;
        this.f289741g.getClass();
    }
}
