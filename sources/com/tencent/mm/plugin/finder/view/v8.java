package com.tencent.mm.plugin.finder.view;

import wq4.az1;
import wq4.h40;

/* loaded from: classes.dex */
public final class v8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f125166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f125167b;

    public v8(FinderFeedLiveNoticeView finderFeedLiveNoticeView, String str) {
        this.f125166a = finderFeedLiveNoticeView;
        this.f125167b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h40 h40Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        FinderFeedLiveNoticeView finderFeedLiveNoticeView = this.f125166a;
        com.tencent.mm.sdk.platformtools.m2.j(finderFeedLiveNoticeView.f123300f, "CgiFinderLiveReceiveConcertTicket errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c + ", errType: " + fVar.f66520a, null);
        if (fVar.f66521b == 0 && fVar.f66520a == 0 && (h40Var = (h40) ((az1) fVar.f66523d).getCustom(1)) != null) {
            ah0.v.V(new u8(finderFeedLiveNoticeView, h40Var, this.f125167b));
        }
        return oh5.f0.f319900a;
    }
}
