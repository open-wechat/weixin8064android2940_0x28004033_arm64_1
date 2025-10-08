package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class f2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f289730d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f289731e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f289732f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k2 f289733g;

    public f2(k2 k2Var, h2 h2Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f289733g = k2Var;
        this.f289730d = h2Var;
        this.f289731e = viewPropertyAnimator;
        this.f289732f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f289731e.setListener(null);
        View view = this.f289732f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f289732f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        h2 h2Var = this.f289730d;
        h3 h3Var = h2Var.f289745a;
        k2 k2Var = this.f289733g;
        k2Var.h(h3Var);
        k2Var.f289798r.remove(h2Var.f289745a);
        k2Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f289730d.f289745a;
        this.f289733g.getClass();
    }
}
