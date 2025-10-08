package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FinderStreamReRankEvent;
import java.util.List;
import wq4.vo2;

/* loaded from: classes2.dex */
public final class pv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderStreamReRankEvent f102905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv(yx yxVar, FinderStreamReRankEvent finderStreamReRankEvent) {
        super(0);
        this.f102904d = yxVar;
        this.f102905e = finderStreamReRankEvent;
    }

    @Override // di5.a
    public Object invoke() {
        FinderStreamReRankEvent finderStreamReRankEvent = this.f102905e;
        List feedIdsList = finderStreamReRankEvent.f51671g.f212698a;
        kotlin.jvm.internal.o.f(feedIdsList, "feedIdsList");
        vo2 resp = finderStreamReRankEvent.f51671g.f212699b;
        kotlin.jvm.internal.o.f(resp, "resp");
        ru ruVar = yx.E1;
        this.f102904d.P0(feedIdsList, resp, true);
        return oh5.f0.f319900a;
    }
}
