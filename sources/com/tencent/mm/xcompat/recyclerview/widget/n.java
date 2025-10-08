package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class n extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f201205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f201206e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f201207f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f201208g;

    public n(q qVar, o oVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f201208g = qVar;
        this.f201205d = oVar;
        this.f201206e = viewPropertyAnimator;
        this.f201207f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f201206e.setListener(null);
        View view = this.f201207f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f201207f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        o oVar = this.f201205d;
        y1 y1Var = oVar.f201219b;
        q qVar = this.f201208g;
        qVar.c(y1Var);
        qVar.f201242r.remove(oVar.f201219b);
        qVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        y1 y1Var = this.f201205d.f201219b;
        this.f201208g.getClass();
    }
}
