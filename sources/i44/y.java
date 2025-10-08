package i44;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class y extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f266859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f266860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f266861f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f266862g;

    public y(b0 b0Var, z zVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f266862g = b0Var;
        this.f266859d = zVar;
        this.f266860e = viewPropertyAnimator;
        this.f266861f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f266860e.setListener(null);
        View view = this.f266861f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f266861f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        z zVar = this.f266859d;
        h3 h3Var = zVar.f266864b;
        b0 b0Var = this.f266862g;
        b0Var.h(h3Var);
        b0Var.f266758r.remove(zVar.f266864b);
        b0Var.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f266859d.f266864b;
        this.f266862g.getClass();
    }
}
