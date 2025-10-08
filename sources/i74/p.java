package i74;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ View f268121d;

    /* renamed from: e */
    public final /* synthetic */ c0 f268122e;

    public p(View view, c0 c0Var) {
        this.f268121d = view;
        this.f268122e = c0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        View view = this.f268121d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ting/audiopush/TingAudioPushTipsManager$dismiss$1$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ting/audiopush/TingAudioPushTipsManager$dismiss$1$1$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c0 c0Var = this.f268122e;
        ViewManager viewManager = c0Var.f268081a;
        if (viewManager != null) {
            viewManager.removeView(this.f268121d);
        }
        c0Var.f268081a = null;
        c0Var.f268083c = null;
    }
}
