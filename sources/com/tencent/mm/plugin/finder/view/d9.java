package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.view.notice.NoticeStatusView;

/* loaded from: classes2.dex */
public final class d9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderFeedLiveNoticeView f124026d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f124027e;

    /* renamed from: f */
    public final /* synthetic */ ko2.e0 f124028f;

    /* renamed from: g */
    public final /* synthetic */ NoticeStatusView f124029g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9(FinderFeedLiveNoticeView finderFeedLiveNoticeView, di5.a aVar, ko2.e0 e0Var, NoticeStatusView noticeStatusView) {
        super(0);
        this.f124026d = finderFeedLiveNoticeView;
        this.f124027e = aVar;
        this.f124028f = e0Var;
        this.f124029g = noticeStatusView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f124026d;
        kotlinx.coroutines.l.d(finderFeedLiveNoticeView.f123298d, null, null, new c9(this.f124027e, this.f124028f, this.f124029g, finderFeedLiveNoticeView, null), 3, null);
        return oh5.f0.f319900a;
    }
}
