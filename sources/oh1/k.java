package oh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.h0;

/* loaded from: classes3.dex */
public final class k extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f319549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f319550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f319551f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f319552g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f319553h;

    public k(q qVar, c cVar, ViewPropertyAnimator viewPropertyAnimator, h0 h0Var, View view) {
        this.f319549d = qVar;
        this.f319550e = cVar;
        this.f319551f = viewPropertyAnimator;
        this.f319552g = h0Var;
        this.f319553h = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f319551f.setListener(null);
        ValueAnimator valueAnimator = (ValueAnimator) this.f319552g.f292782d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View view = this.f319553h;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$animateChangeImpl$6", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$animateChangeImpl$6", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = this.f319553h;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c cVar = this.f319550e;
        h3 h3Var = cVar.f319525b;
        q qVar = this.f319549d;
        qVar.h(h3Var);
        qVar.f319582r.remove(cVar.f319525b);
        qVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        h3 h3Var = this.f319550e.f319525b;
        this.f319549d.getClass();
    }
}
