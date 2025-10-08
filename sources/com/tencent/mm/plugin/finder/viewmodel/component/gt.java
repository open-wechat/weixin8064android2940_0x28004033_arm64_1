package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class gt implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f126486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126487e;

    public gt(View view, c75.s0 s0Var) {
        this.f126486d = view;
        this.f126487e = s0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(it, "it");
        View view = this.f126486d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ((Integer) animatedValue).intValue();
        view.requestLayout();
        c75.s0 s0Var = this.f126487e;
        RecyclerView recyclerViewL = s0Var.l();
        if (recyclerViewL == null || (adapter = recyclerViewL.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(s0Var.getAdapterPosition(), new oh5.l(47, null));
    }
}
