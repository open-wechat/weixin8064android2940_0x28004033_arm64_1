package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class fa0 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f126341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ha0 f126342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f126343f;

    public fa0(View view, ha0 ha0Var, c75.s0 s0Var) {
        this.f126341d = view;
        this.f126342e = ha0Var;
        this.f126343f = s0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        View viewN;
        View viewN2;
        RecyclerView recyclerViewL;
        androidx.recyclerview.widget.c2 adapter;
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f126341d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem$showWithAnimation$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/IFinderDescPanelItem$showWithAnimation$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ha0 ha0Var = this.f126342e;
        ha0Var.getClass();
        c75.s0 holder = this.f126343f;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (((FinderDescPanelUIC) ((oh5.n) ha0Var.f126539d).getValue()) != null) {
            sf2.j5 j5Var = (sf2.j5) holder.f20435i;
            if (j5Var instanceof sf2.r1) {
                if (holder.getAdapterPosition() < 0 || (recyclerViewL = holder.l()) == null || (adapter = recyclerViewL.getAdapter()) == null) {
                    return;
                }
                adapter.notifyItemChanged(holder.getAdapterPosition(), new oh5.l(47, null));
                return;
            }
            if (!(j5Var instanceof sf2.c1) || (viewN = holder.n(R.id.g1y)) == null || (viewN2 = holder.n(R.id.h8n)) == null) {
                return;
            }
            viewN2.post(new ja(holder, viewN2, viewN));
        }
    }
}
