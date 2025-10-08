package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class pf implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPostOriginView f124799a;

    public pf(FinderPostOriginView finderPostOriginView) {
        this.f124799a = finderPostOriginView;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        int i16 = FinderPostOriginView.B;
        this.f124799a.g(z16, true);
    }
}
