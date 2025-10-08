package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f102575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102576e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102577f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderInteractionSearchFeedLoader f102578g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f102579h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f102580i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(y2 y2Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderInteractionSearchFeedLoader finderInteractionSearchFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102575d = y2Var;
        this.f102576e = b1Var;
        this.f102577f = q3Var;
        this.f102578g = finderInteractionSearchFeedLoader;
        this.f102579h = lVar;
        this.f102580i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        y2 y2Var = this.f102575d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102576e;
        s65.q3 q3Var = this.f102577f;
        y2Var.convertOpToReason(b1Var, q3Var);
        this.f102578g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102579h;
        if (lVar != null) {
            lVar.invoke(this.f102580i);
        }
        return oh5.f0.f319900a;
    }
}
