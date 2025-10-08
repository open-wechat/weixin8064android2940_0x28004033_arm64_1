package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.events.FinderTimelineRefreshEvent;

/* loaded from: classes2.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineRefreshEvent f100386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ la f100387e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(FinderTimelineRefreshEvent finderTimelineRefreshEvent, la laVar) {
        super(0);
        this.f100386d = finderTimelineRefreshEvent;
        this.f100387e = laVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f100386d.f51679g.f213585a;
        la laVar = this.f100387e;
        if (i16 == laVar.f101410m) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", "autoRefreshEventListener: trigger refresh tabType = " + laVar.f101410m, null);
            j1 j1Var = laVar.f103192f;
            ua uaVar = j1Var instanceof ua ? (ua) j1Var : null;
            if (uaVar != null) {
                uaVar.f101166n.postDelayed(new na(uaVar, false), 150L);
            }
        }
        return oh5.f0.f319900a;
    }
}
