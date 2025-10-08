package com.tencent.mm.plugin.finder.view;

/* loaded from: classes10.dex */
public final class vi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f125190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(FinderSnsHeaderView finderSnsHeaderView, int i16, int i17) {
        super(0);
        this.f125190d = finderSnsHeaderView;
        this.f125191e = i16;
        this.f125192f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter = this.f125190d.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(this.f125191e, this.f125192f);
        }
        return oh5.f0.f319900a;
    }
}
