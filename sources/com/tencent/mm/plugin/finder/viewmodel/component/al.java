package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class al extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f125759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f125760e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fl f125761f;

    public al(FrameLayout frameLayout, View view, fl flVar) {
        this.f125759d = frameLayout;
        this.f125760e = view;
        this.f125761f = flVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f125759d.removeView(this.f125760e);
        fl flVar = this.f125761f;
        View viewFindViewById = flVar.findViewById(R.id.nfb);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showTeenModeAnimLayout$2$3$4$onAnimationEnd$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showTeenModeAnimLayout$2$3$4$onAnimationEnd$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) flVar.findViewById(R.id.nuq);
        if (finderEdgeTransparentView == null) {
            return;
        }
        finderEdgeTransparentView.setEnable(false);
    }
}
