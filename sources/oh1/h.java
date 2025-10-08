package oh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f319542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f319543e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f319544f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f319545g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f319546h;

    public h(q qVar, c cVar, ViewPropertyAnimator viewPropertyAnimator, AnimatorSet animatorSet, View view) {
        this.f319542d = qVar;
        this.f319543e = cVar;
        this.f319544f = viewPropertyAnimator;
        this.f319545g = animatorSet;
        this.f319546h = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f319544f.setListener(null);
        this.f319545g.cancel();
        View view = this.f319546h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$animateChangeImpl$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$animateChangeImpl$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f319546h;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c cVar = this.f319543e;
        h3 h3Var = cVar.f319524a;
        q qVar = this.f319542d;
        qVar.h(h3Var);
        qVar.f319582r.remove(cVar.f319524a);
        qVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        h3 h3Var = this.f319543e.f319524a;
        this.f319542d.getClass();
    }
}
