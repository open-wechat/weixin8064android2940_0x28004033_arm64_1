package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.autogen.events.FeedDeleteEvent;

/* loaded from: classes2.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedDeleteEvent f121419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMsgFeedDetailUI f121420e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(FeedDeleteEvent feedDeleteEvent, FinderMsgFeedDetailUI finderMsgFeedDetailUI) {
        super(0);
        this.f121419d = feedDeleteEvent;
        this.f121420e = finderMsgFeedDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        FeedDeleteEvent feedDeleteEvent = this.f121419d;
        long j16 = feedDeleteEvent.f51594g.f212690a;
        FinderMsgFeedDetailUI finderMsgFeedDetailUI = this.f121420e;
        if (j16 == finderMsgFeedDetailUI.f120979u) {
            com.tencent.mm.sdk.platformtools.m2.j(finderMsgFeedDetailUI.f120976r, feedDeleteEvent.f51594g.f212690a + " delete, finish", null);
            finderMsgFeedDetailUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
