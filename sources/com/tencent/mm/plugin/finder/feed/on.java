package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class on extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f102806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on(gp gpVar) {
        super(0);
        this.f102806d = gpVar;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        tp tpVar = this.f102806d.f100977u;
        if (tpVar != null && (adapter = tpVar.getRecyclerView().getAdapter()) != null) {
            adapter.notifyItemChanged(0, new oh5.l(12, null));
        }
        return oh5.f0.f319900a;
    }
}
