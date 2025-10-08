package i44;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h3 f266762d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f266763e;

    /* renamed from: f */
    public final /* synthetic */ View f266764f;

    /* renamed from: g */
    public final /* synthetic */ k f266765g;

    public d(k kVar, h3 h3Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f266765g = kVar;
        this.f266762d = h3Var;
        this.f266763e = viewPropertyAnimator;
        this.f266764f = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f266763e.setListener(null);
        View view = this.f266764f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionCommonUsedWeAppItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionCommonUsedWeAppItemAnimator$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        k kVar = this.f266765g;
        h3 h3Var = this.f266762d;
        kVar.y(h3Var);
        kVar.f266812q.remove(h3Var);
        kVar.E();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f266765g.C(this.f266762d);
    }
}
