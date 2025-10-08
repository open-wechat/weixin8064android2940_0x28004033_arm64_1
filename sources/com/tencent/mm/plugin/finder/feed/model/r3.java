package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s3 f102431d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102432e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102433f;

    /* renamed from: g */
    public final /* synthetic */ FinderLikedFeedLoader f102434g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102435h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102436i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(s3 s3Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderLikedFeedLoader finderLikedFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102431d = s3Var;
        this.f102432e = b1Var;
        this.f102433f = q3Var;
        this.f102434g = finderLikedFeedLoader;
        this.f102435h = lVar;
        this.f102436i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        s3 s3Var = this.f102431d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102432e;
        s65.q3 q3Var = this.f102433f;
        s3Var.convertOpToReason(b1Var, q3Var);
        this.f102434g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102435h;
        if (lVar != null) {
            lVar.invoke(this.f102436i);
        }
        return oh5.f0.f319900a;
    }
}
