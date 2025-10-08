package com.tencent.mm.plugin.finder.profile.filter;

import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFilterView f116456d;

    /* renamed from: e */
    public final /* synthetic */ FlowLayoutManager f116457e;

    /* renamed from: f */
    public final /* synthetic */ boolean f116458f;

    public n(FinderTopicFilterView finderTopicFilterView, FlowLayoutManager flowLayoutManager, boolean z16) {
        this.f116456d = finderTopicFilterView;
        this.f116457e = flowLayoutManager;
        this.f116458f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f116457e.f116380m;
        FinderTopicFilterView finderTopicFilterView = this.f116456d;
        finderTopicFilterView.setFoldHeight(i16 + is4.a.b(finderTopicFilterView.getContext(), 8));
        if (this.f116458f) {
            finderTopicFilterView.e(0, finderTopicFilterView.foldHeight, 0.0f, 1.0f);
        } else {
            finderTopicFilterView.e(finderTopicFilterView.foldHeight, 0, 1.0f, 0.0f);
        }
    }
}
