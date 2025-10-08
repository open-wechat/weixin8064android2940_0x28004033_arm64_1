package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderEdgeTransparentView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class xk extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f128318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl f128319e;

    public xk(View view, fl flVar) {
        this.f128318d = view;
        this.f128319e = flVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f128318d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$2$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$showRedDotBubble$2$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FinderEdgeTransparentView finderEdgeTransparentView = (FinderEdgeTransparentView) this.f128319e.findViewById(R.id.nuq);
        if (finderEdgeTransparentView == null) {
            return;
        }
        finderEdgeTransparentView.setEnable(false);
    }
}
