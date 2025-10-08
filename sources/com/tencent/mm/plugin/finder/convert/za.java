package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class za extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za(BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f99382d = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFinderFeed baseFinderFeed = this.f99382d;
        baseFinderFeed.getFeedObject().setLiveNoticeHide();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "#refreshFinderLiveNoticeView id=" + baseFinderFeed.getFeedObject().getFeedObject().getId() + " setLiveNoticeHide", null);
        return oh5.f0.f319900a;
    }
}
