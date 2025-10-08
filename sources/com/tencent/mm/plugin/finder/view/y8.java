package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class y8 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f125363d;

    public y8(FinderFeedLiveNoticeView finderFeedLiveNoticeView) {
        this.f125363d = finderFeedLiveNoticeView;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f125363d;
        g4Var.d(4, finderFeedLiveNoticeView.getContext().getResources().getColor(R.color.f35373ac), finderFeedLiveNoticeView.getContext().getResources().getString(R.string.f47617e22));
    }
}
