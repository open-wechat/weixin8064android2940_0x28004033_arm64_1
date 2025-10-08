package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class s extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f7900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f7901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f7902f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f7903g;

    public s(z zVar, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f7903g = zVar;
        this.f7900d = h3Var;
        this.f7901e = viewPropertyAnimator;
        this.f7902f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f7901e.setListener(null);
        View view = this.f7902f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        z zVar = this.f7903g;
        h3 h3Var = this.f7900d;
        zVar.y(h3Var);
        zVar.f7995q.remove(h3Var);
        zVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f7903g.C(this.f7900d);
    }
}
