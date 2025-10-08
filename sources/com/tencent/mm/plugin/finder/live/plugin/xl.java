package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.Animator;
import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class xl implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm f109036d;

    public xl(dm dmVar) {
        this.f109036d = dmVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p06, "p0");
        dm dmVar = this.f109036d;
        dmVar.f(false);
        Object target = dmVar.A.getTarget();
        View view = target instanceof View ? (View) target : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo$registerCntTransferAnimatorSetListener$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveGiftQueuePlugin$BulletShowingInfo$registerCntTransferAnimatorSetListener$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        Object target2 = dmVar.f106423y.getTarget();
        View view2 = target2 instanceof View ? (View) target2 : null;
        if (view2 != null) {
            view2.setScaleX(1.0f);
        }
        Object target3 = dmVar.f106424z.getTarget();
        View view3 = target3 instanceof View ? (View) target3 : null;
        if (view3 == null) {
            return;
        }
        view3.setScaleY(1.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f109036d.f(true);
    }
}
