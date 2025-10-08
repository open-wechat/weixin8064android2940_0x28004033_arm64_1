package kr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h3 f293657d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f293658e;

    /* renamed from: f */
    public final /* synthetic */ View f293659f;

    /* renamed from: g */
    public final /* synthetic */ k f293660g;

    public d(k kVar, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f293660g = kVar;
        this.f293657d = h3Var;
        this.f293658e = viewPropertyAnimator;
        this.f293659f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f293658e.setListener(null);
        View view = this.f293659f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        k kVar = this.f293660g;
        h3 h3Var = this.f293657d;
        kVar.y(h3Var);
        kVar.f293700q.remove(h3Var);
        kVar.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f293660g.C(this.f293657d);
    }
}
