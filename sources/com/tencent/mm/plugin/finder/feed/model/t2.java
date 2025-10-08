package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f102476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102478f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderHotWordFeedLoader f102479g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f102480h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f102481i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(u2 u2Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderHotWordFeedLoader finderHotWordFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102476d = u2Var;
        this.f102477e = b1Var;
        this.f102478f = q3Var;
        this.f102479g = finderHotWordFeedLoader;
        this.f102480h = lVar;
        this.f102481i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        u2 u2Var = this.f102476d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102477e;
        s65.q3 q3Var = this.f102478f;
        u2Var.convertOpToReason(b1Var, q3Var);
        this.f102479g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102480h;
        if (lVar != null) {
            lVar.invoke(this.f102481i);
        }
        return oh5.f0.f319900a;
    }
}
