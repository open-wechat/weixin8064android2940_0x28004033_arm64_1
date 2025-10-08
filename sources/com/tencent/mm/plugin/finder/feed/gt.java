package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class gt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lt f100984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt(lt ltVar) {
        super(0);
        this.f100984d = ltVar;
    }

    @Override // di5.a
    public Object invoke() {
        lt ltVar = this.f100984d;
        RecyclerView recyclerView = ltVar.f().getRecyclerView();
        if (recyclerView != null) {
            ltVar.f101461q.getClass();
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
            androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, 512L, false, 2, null);
            Integer numValueOf = h3VarV != null ? Integer.valueOf(h3VarV.getAdapterPosition()) : null;
            if (numValueOf != null) {
                numValueOf.intValue();
                androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemChanged(numValueOf.intValue());
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
