package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class w extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f7946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f7947e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f7948f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f7949g;

    public w(z zVar, x xVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f7949g = zVar;
        this.f7946d = xVar;
        this.f7947e = viewPropertyAnimator;
        this.f7948f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f7947e.setListener(null);
        View view = this.f7948f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f7948f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        x xVar = this.f7946d;
        h3 h3Var = xVar.f7964b;
        z zVar = this.f7949g;
        zVar.h(h3Var);
        zVar.f7996r.remove(xVar.f7964b);
        zVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f7946d.f7964b;
        this.f7949g.getClass();
    }
}
