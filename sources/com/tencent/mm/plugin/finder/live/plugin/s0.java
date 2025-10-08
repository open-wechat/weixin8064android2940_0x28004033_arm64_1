package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s0 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f108195d;

    public s0(t0 t0Var) {
        this.f108195d = t0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f108195d.f108334v = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        StringBuilder sb6 = new StringBuilder("startAnimateProgress onAnimationEnd:");
        t0 t0Var = this.f108195d;
        sb6.append(t0Var.f108331s.getProgress());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoTimerPlugin", sb6.toString(), null);
        t0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoTimerPlugin", "hidePreTimerProgress", null);
        View view = t0Var.f108330r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdVideoTimerPlugin", "hidePreTimerProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdVideoTimerPlugin", "hidePreTimerProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (t0Var.f108329q.getVisibility() == 8) {
            t0Var.K0(8);
        }
        t0Var.f108334v = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
