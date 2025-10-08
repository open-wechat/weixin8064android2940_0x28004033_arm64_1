package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.bj2;

/* loaded from: classes2.dex */
public final class sb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f98827e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bj2 f98828f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(BaseFinderFeed baseFinderFeed, od odVar, bj2 bj2Var) {
        super(0);
        this.f98826d = baseFinderFeed;
        this.f98827e = odVar;
        this.f98828f = bj2Var;
    }

    @Override // di5.a
    public Object invoke() {
        BaseFinderFeed baseFinderFeed = this.f98826d;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "startUnlock preload ".concat(ah0.v.t(baseFinderFeed.getItemId())), null);
        ((d42.g) this.f98827e.f98484f).r0(this.f98828f, baseFinderFeed.getItemId());
        return oh5.f0.f319900a;
    }
}
