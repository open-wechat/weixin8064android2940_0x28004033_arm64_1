package kr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class g extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f293671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f293672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f293673f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f293674g;

    public g(k kVar, i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f293674g = kVar;
        this.f293671d = iVar;
        this.f293672e = viewPropertyAnimator;
        this.f293673f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f293672e.setListener(null);
        View view = this.f293673f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f293673f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        i iVar = this.f293671d;
        h3 h3Var = iVar.f293679a;
        k kVar = this.f293674g;
        kVar.h(h3Var);
        kVar.f293701r.remove(iVar.f293679a);
        kVar.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f293671d.f293679a;
        this.f293674g.getClass();
    }
}
