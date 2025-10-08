package kr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class e extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h3 f293661d;

    /* renamed from: e */
    public final /* synthetic */ View f293662e;

    /* renamed from: f */
    public final /* synthetic */ ViewPropertyAnimator f293663f;

    /* renamed from: g */
    public final /* synthetic */ k f293664g;

    public e(k kVar, h3 h3Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f293664g = kVar;
        this.f293661d = h3Var;
        this.f293662e = view;
        this.f293663f = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        View view = this.f293662e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator$5", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator$5", "onAnimationCancel", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f293663f.setListener(null);
        k kVar = this.f293664g;
        h3 h3Var = this.f293661d;
        kVar.h(h3Var);
        kVar.f293698o.remove(h3Var);
        kVar.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f293664g.getClass();
    }
}
