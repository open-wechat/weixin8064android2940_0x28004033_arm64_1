package com.tencent.mm.plugin.finder.view;

/* loaded from: classes10.dex */
public final class xi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f125338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125339e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125340f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi(FinderSnsHeaderView finderSnsHeaderView, int i16, int i17) {
        super(0);
        this.f125338d = finderSnsHeaderView;
        this.f125339e = i16;
        this.f125340f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter;
        FinderSnsHeaderView finderSnsHeaderView = this.f125338d;
        androidx.recyclerview.widget.c2 adapter2 = finderSnsHeaderView.getRecyclerView().getAdapter();
        int i16 = this.f125339e;
        if (adapter2 != null) {
            adapter2.notifyItemRangeInserted(i16, this.f125340f);
        }
        if (i16 > 0 && (adapter = finderSnsHeaderView.getRecyclerView().getAdapter()) != null) {
            adapter.notifyItemChanged(i16 - 1);
        }
        return oh5.f0.f319900a;
    }
}
