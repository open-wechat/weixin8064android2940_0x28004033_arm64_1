package com.tencent.mm.plugin.finder.view;

/* loaded from: classes10.dex */
public final class yi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f125379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125380e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125381f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(FinderSnsHeaderView finderSnsHeaderView, int i16, int i17) {
        super(0);
        this.f125379d = finderSnsHeaderView;
        this.f125380e = i16;
        this.f125381f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        FinderSnsHeaderView finderSnsHeaderView = this.f125379d;
        androidx.recyclerview.widget.c2 adapter = finderSnsHeaderView.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeRemoved(this.f125380e, this.f125381f);
        }
        finderSnsHeaderView.a();
        return oh5.f0.f319900a;
    }
}
