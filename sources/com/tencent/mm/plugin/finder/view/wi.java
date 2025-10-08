package com.tencent.mm.plugin.finder.view;

/* loaded from: classes10.dex */
public final class wi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f125264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125265e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f125266f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f125267g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(FinderSnsHeaderView finderSnsHeaderView, int i16, int i17, Object obj) {
        super(0);
        this.f125264d = finderSnsHeaderView;
        this.f125265e = i16;
        this.f125266f = i17;
        this.f125267g = obj;
    }

    @Override // di5.a
    public Object invoke() {
        androidx.recyclerview.widget.c2 adapter = this.f125264d.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(this.f125265e, this.f125266f, this.f125267g);
        }
        return oh5.f0.f319900a;
    }
}
