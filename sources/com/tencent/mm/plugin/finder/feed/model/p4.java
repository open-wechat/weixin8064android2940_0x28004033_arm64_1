package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q4 f102386d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102387e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102388f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f102389g;

    /* renamed from: h */
    public final /* synthetic */ IResponse f102390h;

    /* renamed from: i */
    public final /* synthetic */ FinderMemberAllFeedLoader f102391i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(q4 q4Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, di5.l lVar, IResponse iResponse, FinderMemberAllFeedLoader finderMemberAllFeedLoader) {
        super(0);
        this.f102386d = q4Var;
        this.f102387e = b1Var;
        this.f102388f = q3Var;
        this.f102389g = lVar;
        this.f102390h = iResponse;
        this.f102391i = finderMemberAllFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        q4 q4Var = this.f102386d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102387e;
        s65.q3 q3Var = this.f102388f;
        q4Var.convertOpToReason(b1Var, q3Var);
        di5.l lVar = this.f102389g;
        if (lVar != null) {
            lVar.invoke(this.f102390h);
        }
        this.f102391i.getDispatcher().g(q3Var);
        return oh5.f0.f319900a;
    }
}
