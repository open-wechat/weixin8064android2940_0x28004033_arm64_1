package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xb f103057d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(xb xbVar) {
        super(0);
        this.f103057d = xbVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        r0 r0Var = this.f103057d.f101373g;
        if (r0Var != null && (recyclerView = r0Var.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemChanged(0, new oh5.l(12, null));
        }
        return oh5.f0.f319900a;
    }
}
