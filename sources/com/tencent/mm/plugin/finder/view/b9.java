package com.tencent.mm.plugin.finder.view;

/* loaded from: classes2.dex */
public final class b9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedLiveNoticeView f123858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(FinderFeedLiveNoticeView finderFeedLiveNoticeView) {
        super(0);
        this.f123858d = finderFeedLiveNoticeView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f123858d;
        finderFeedLiveNoticeView.setVisibility(8);
        di5.a onNoticeDoNotShowClicked = finderFeedLiveNoticeView.getOnNoticeDoNotShowClicked();
        if (onNoticeDoNotShowClicked != null) {
            onNoticeDoNotShowClicked.invoke();
        }
        return oh5.f0.f319900a;
    }
}
