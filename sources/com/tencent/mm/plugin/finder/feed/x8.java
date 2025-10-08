package com.tencent.mm.plugin.finder.feed;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;

/* loaded from: classes2.dex */
public final class x8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z8 f105195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(z8 z8Var) {
        super(1);
        this.f105195d = z8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent ev5 = (MotionEvent) obj;
        kotlin.jvm.internal.o.g(ev5, "ev");
        z8 z8Var = this.f105195d;
        r0 r0Var = z8Var.f101373g;
        RecyclerView recyclerView = r0Var != null ? r0Var.getRecyclerView() : null;
        kotlin.jvm.internal.o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView");
        FinderRecyclerView finderRecyclerView = (FinderRecyclerView) recyclerView;
        RecyclerView.LayoutManager layoutManager = finderRecyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        androidx.recyclerview.widget.h3 h3VarO0 = finderRecyclerView.o0(((LinearLayoutManager) layoutManager).w());
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        KeyEvent.Callback callback = h3VarO0 != null ? h3VarO0.itemView : null;
        boolean zMf = ((com.tencent.mm.feature.finder.live.v4) x0Var).mf(ev5, callback instanceof ViewGroup ? (ViewGroup) callback : null);
        if ((ev5.getAction() == 0 && zMf) || z8Var.f105376v) {
            int action = ev5.getAction();
            if (action == 0) {
                z8Var.f105376v = true;
            } else if (action == 1 || action == 3) {
                z8Var.f105376v = false;
            }
        }
        return Boolean.valueOf(z8Var.f105376v);
    }
}
