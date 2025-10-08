package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class v extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f7932d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f7933e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f7934f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f7935g;

    public v(z zVar, x xVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f7935g = zVar;
        this.f7932d = xVar;
        this.f7933e = viewPropertyAnimator;
        this.f7934f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f7933e.setListener(null);
        View view = this.f7934f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f7934f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        x xVar = this.f7932d;
        h3 h3Var = xVar.f7963a;
        z zVar = this.f7935g;
        zVar.h(h3Var);
        zVar.f7996r.remove(xVar.f7963a);
        zVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f7932d.f7963a;
        this.f7935g.getClass();
    }
}
