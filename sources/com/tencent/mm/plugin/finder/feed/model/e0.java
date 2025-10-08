package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dl.ka;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f101939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f101940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f101941f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(long j16, com.tencent.mm.modelbase.f fVar, m0 m0Var) {
        super(1);
        this.f101939d = j16;
        this.f101940e = fVar;
        this.f101941f = m0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject finderObject;
        sf2.j5 j5Var = (sf2.j5) obj;
        if (j5Var instanceof BaseFinderFeed) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            long id6 = baseFinderFeed.getFeedObject().getId();
            long j16 = this.f101939d;
            if (id6 == j16 && ((baseFinderFeed.getFeedObject().getMediaType() == 2 || baseFinderFeed.getFeedObject().getMediaType() == 4) && (finderObject = (FinderObject) ((wz0) this.f101940e.f66523d).getCustom(2)) != null)) {
                boolean isHistoryFeed = baseFinderFeed.getIsHistoryFeed();
                m0 m0Var = this.f101941f;
                if (!isHistoryFeed || baseFinderFeed.getFeedObject().isUrlValid()) {
                    baseFinderFeed.getFeedObject().setCommentCount(finderObject.getCommentCount());
                    baseFinderFeed.getFeedObject().setLikeCount(finderObject.getLikeCount());
                    baseFinderFeed.getFeedObject().setForwardCount(finderObject.getForwardCount());
                    baseFinderFeed.getFeedObject().getFeedObject().setPlayhistory_info(finderObject.getPlayhistory_info());
                    FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                    ka kaVar = feedUpdateEvent.f51600g;
                    kaVar.f213389a = j16;
                    kaVar.f213390b = 20;
                    if (!m0Var.f102297r.containsKey(Long.valueOf(j16))) {
                        m0Var.f102297r.put(Long.valueOf(j16), feedUpdateEvent);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(m0Var.f102290h, "preloadFirstPageComment: notify feed full update, feedId = ".concat(ah0.v.t(j16)), null);
                    FeedUpdateEvent feedUpdateEvent2 = new FeedUpdateEvent();
                    ka kaVar2 = feedUpdateEvent2.f51600g;
                    kaVar2.f213389a = j16;
                    kaVar2.f213398j = 1;
                    kaVar2.f213390b = 0;
                    feedUpdateEvent2.e();
                    if (m0Var.f102289g instanceof FinderHomeUI) {
                        ah0.v.V(new c0(m0Var));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
