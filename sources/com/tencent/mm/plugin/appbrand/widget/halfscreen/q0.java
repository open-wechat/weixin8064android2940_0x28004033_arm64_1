package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.l5;

/* loaded from: classes8.dex */
public final class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.widget.c0 f85955d;

    /* renamed from: e */
    public final /* synthetic */ u0 f85956e;

    public q0(com.tencent.mm.plugin.appbrand.widget.c0 c0Var, u0 u0Var) {
        this.f85955d = c0Var;
        this.f85956e = u0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        View rootView;
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.plugin.appbrand.widget.c0 c0Var = com.tencent.mm.plugin.appbrand.widget.c0.f85813g;
        u0 u0Var = this.f85956e;
        com.tencent.mm.plugin.appbrand.widget.c0 c0Var2 = this.f85955d;
        if (c0Var2 != c0Var && c0Var2 != com.tencent.mm.plugin.appbrand.widget.c0.f85814h) {
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            u0Var.d(((Integer) animatedValue).intValue());
            return;
        }
        com.tencent.mm.plugin.appbrand.widget.q qVar = u0Var.f85974g;
        Object animatedValue2 = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        qVar.setTop(((Integer) animatedValue2).intValue());
        k6 runtime = u0Var.f85968a.f79175w2.f85925a;
        kotlin.jvm.internal.o.g(runtime, "runtime");
        l5 l5VarD0 = runtime.d0();
        View viewFindViewById = (l5VarD0 == null || (rootView = l5VarD0.getRootView()) == null) ? null : rootView.findViewById(R.id.w_);
        yc1.e eVar = viewFindViewById instanceof yc1.e ? (yc1.e) viewFindViewById : null;
        if (eVar != null) {
            View view = eVar.f433707g;
            if (kotlin.jvm.internal.o.b(view != null ? view.getParent() : null, eVar) && eVar.f433706f != null) {
                View view2 = eVar.f433707g;
                kotlin.jvm.internal.o.d(view2);
                int top = view2.getTop();
                ViewGroup viewGroup = eVar.f433706f;
                kotlin.jvm.internal.o.d(viewGroup);
                ViewGroup viewGroup2 = eVar.f433706f;
                kotlin.jvm.internal.o.d(viewGroup2);
                viewGroup.setTop(top - viewGroup2.getMeasuredHeight());
            }
        }
        u0Var.o(u0Var.f85974g.getLeft(), u0Var.f85974g.getTop(), u0Var.f85974g.getRight(), u0Var.f85974g.getBottom());
    }
}
