package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class y50 extends z22.z {

    /* renamed from: d */
    public final /* synthetic */ b60 f128359d;

    /* renamed from: e */
    public final /* synthetic */ View f128360e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.c0 f128361f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.h0 f128362g;

    public y50(b60 b60Var, View view, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.h0 h0Var) {
        this.f128359d = b60Var;
        this.f128360e = view;
        this.f128361f = c0Var;
        this.f128362g = h0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        b60 b60Var = this.f128359d;
        View view = b60Var.f125818d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedGuideUIC$checkShow$2$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSpeedGuideUIC$checkShow$2$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f128360e.animate().setStartDelay(3000L).setDuration(300L).alpha(0.0f).setListener(new x50(this.f128361f, this.f128362g, b60Var)).start();
    }
}
