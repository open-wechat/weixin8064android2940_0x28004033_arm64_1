package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class m extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f201196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f201197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f201198f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f201199g;

    public m(q qVar, o oVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f201199g = qVar;
        this.f201196d = oVar;
        this.f201197e = viewPropertyAnimator;
        this.f201198f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f201197e.setListener(null);
        View view = this.f201198f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f201198f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        o oVar = this.f201196d;
        y1 y1Var = oVar.f201218a;
        q qVar = this.f201199g;
        qVar.c(y1Var);
        qVar.f201242r.remove(oVar.f201218a);
        qVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        y1 y1Var = this.f201196d.f201218a;
        this.f201199g.getClass();
    }
}
