package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class u6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y6 f104776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(y6 y6Var) {
        super(0);
        this.f104776d = y6Var;
    }

    @Override // di5.a
    public Object invoke() {
        y6 y6Var = this.f104776d;
        androidx.recyclerview.widget.c2 adapter = ((WxRecyclerView) ((oh5.n) y6Var.f104916h).getValue()).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        if (y6Var.f()) {
            y6Var.e().setVisibility(0);
        } else {
            y6Var.e().setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
