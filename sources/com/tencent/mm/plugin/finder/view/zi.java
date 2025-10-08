package com.tencent.mm.plugin.finder.view;

/* loaded from: classes10.dex */
public final class zi extends s65.w {

    /* renamed from: d */
    public final /* synthetic */ FinderSnsHeaderView f125431d;

    public zi(FinderSnsHeaderView finderSnsHeaderView) {
        this.f125431d = finderSnsHeaderView;
    }

    @Override // s65.w, s65.m1
    public void onChanged() {
        ah0.v.V(new ui(this.f125431d));
    }

    @Override // s65.w, s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        ah0.v.V(new vi(this.f125431d, i16, i17));
    }

    @Override // s65.w, s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        ah0.v.V(new xi(this.f125431d, i16, i17));
    }

    @Override // s65.w, s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        ah0.v.V(new yi(this.f125431d, i16, i17));
    }

    @Override // s65.w, s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        ah0.v.V(new wi(this.f125431d, i16, i17, obj));
    }
}
