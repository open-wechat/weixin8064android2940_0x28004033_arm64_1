package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.View;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import h21.w2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class u extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f85967d;

    public u(j0 j0Var) {
        this.f85967d = j0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        ResultReceiver resultReceiver;
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = this.f85967d.e().f72945p;
        if (weAppHalfScreenStatusChangeListener == null || (resultReceiver = weAppHalfScreenStatusChangeListener.f72976e) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        w2[] w2VarArr = w2.f258406d;
        bundle.putInt("action", 2);
        bundle.putBoolean("isAnimationBegin", false);
        resultReceiver.send(0, bundle);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        ResultReceiver resultReceiver;
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        j0 j0Var = this.f85967d;
        j0Var.f85927c = true;
        Object parent = j0Var.f85925a.f70478r.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$onActivityEnterAnimationComplete$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/halfscreen/HalfScreenManger$onActivityEnterAnimationComplete$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener = j0Var.e().f72945p;
        if (weAppHalfScreenStatusChangeListener == null || (resultReceiver = weAppHalfScreenStatusChangeListener.f72976e) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        w2[] w2VarArr = w2.f258406d;
        bundle.putInt("action", 2);
        bundle.putBoolean("isAnimationBegin", true);
        resultReceiver.send(0, bundle);
    }
}
