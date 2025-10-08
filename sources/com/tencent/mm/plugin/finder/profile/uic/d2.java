package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g2 f116676d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(g2 g2Var) {
        super(0);
        this.f116676d = g2Var;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = this.f116676d.getRlLayout().getRecyclerView();
        kotlin.jvm.internal.o.d(recyclerView);
        return recyclerView;
    }
}
