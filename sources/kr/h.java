package kr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f293675d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f293676e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f293677f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f293678g;

    public h(k kVar, i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f293678g = kVar;
        this.f293675d = iVar;
        this.f293676e = viewPropertyAnimator;
        this.f293677f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f293676e.setListener(null);
        View view = this.f293677f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator$8", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f293677f;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        i iVar = this.f293675d;
        h3 h3Var = iVar.f293680b;
        k kVar = this.f293678g;
        kVar.h(h3Var);
        kVar.f293701r.remove(iVar.f293680b);
        kVar.G();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        h3 h3Var = this.f293675d.f293680b;
        this.f293678g.getClass();
    }
}
