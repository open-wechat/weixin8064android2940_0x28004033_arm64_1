package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s8 f101314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f101315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(s8 s8Var, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f101314d = s8Var;
        this.f101315e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter2;
        s8 s8Var = this.f101314d;
        r0 r0Var2 = s8Var.f101373g;
        if (r0Var2 != null && (recyclerView2 = r0Var2.getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
            adapter2.notifyItemChanged(0, new oh5.l(12, null));
        }
        if (s8Var.A != 0 && !((FinderItem) this.f101315e.f292782d).isMemberFeed() && (r0Var = s8Var.f101373g) != null && (recyclerView = r0Var.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyItemChanged(0, new oh5.l(53, Long.valueOf(s8Var.A)));
        }
        return oh5.f0.f319900a;
    }
}
