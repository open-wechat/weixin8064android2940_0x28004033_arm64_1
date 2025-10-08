package e55;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ c1 f218817d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f218818e;

    public j0(c1 c1Var, ViewPropertyAnimator viewPropertyAnimator) {
        this.f218817d = c1Var;
        this.f218818e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        c1 c1Var = this.f218817d;
        c1Var.f218724f = false;
        View viewE = c1Var.e();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen", "closeFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewE, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen", "closeFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d55.g gVar = c1Var.f218720b;
        gVar.getSizeAnimController().a(false);
        c1Var.f(c1Var.f218721c);
        gVar.k().post(new r0(c1Var));
        this.f218818e.setListener(null);
        c1Var.d().setTranslationY(0.0f);
        c1Var.d().setTranslationX(0.0f);
    }
}
