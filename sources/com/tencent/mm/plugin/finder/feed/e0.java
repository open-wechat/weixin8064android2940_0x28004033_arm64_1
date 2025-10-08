package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class e0 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f100748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100749e;

    public e0(l0 l0Var, BaseFinderFeed baseFinderFeed) {
        this.f100748d = l0Var;
        this.f100749e = baseFinderFeed;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        this.f100748d.getClass();
        BaseFinderFeed feed = this.f100749e;
        kotlin.jvm.internal.o.g(feed, "feed");
    }
}
