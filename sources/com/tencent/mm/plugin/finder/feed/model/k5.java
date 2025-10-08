package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l5 f102240d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102241e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102242f;

    /* renamed from: g */
    public final /* synthetic */ FinderMixAllFeedLoader f102243g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102244h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102245i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(l5 l5Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderMixAllFeedLoader finderMixAllFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102240d = l5Var;
        this.f102241e = b1Var;
        this.f102242f = q3Var;
        this.f102243g = finderMixAllFeedLoader;
        this.f102244h = lVar;
        this.f102245i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f102240d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102241e;
        s65.q3 q3Var = this.f102242f;
        l5Var.convertOpToReason(b1Var, q3Var);
        this.f102243g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102244h;
        if (lVar != null) {
            lVar.invoke(this.f102245i);
        }
        return oh5.f0.f319900a;
    }
}
