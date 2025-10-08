package oh1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ q f319560d;

    /* renamed from: e */
    public final /* synthetic */ h3 f319561e;

    /* renamed from: f */
    public final /* synthetic */ ViewPropertyAnimator f319562f;

    /* renamed from: g */
    public final /* synthetic */ View f319563g;

    public m(q qVar, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f319560d = qVar;
        this.f319561e = h3Var;
        this.f319562f = viewPropertyAnimator;
        this.f319563g = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f319562f.setListener(null);
        View view = this.f319563g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$animateRemoveImpl$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$animateRemoveImpl$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        q qVar = this.f319560d;
        h3 h3Var = this.f319561e;
        qVar.y(h3Var);
        qVar.f319581q.remove(h3Var);
        qVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        this.f319560d.C(this.f319561e);
    }
}
