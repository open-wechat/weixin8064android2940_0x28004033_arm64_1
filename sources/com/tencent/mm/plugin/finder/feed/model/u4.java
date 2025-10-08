package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f102510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102512f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderMemberFeedLoader f102513g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f102514h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f102515i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(v4 v4Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderMemberFeedLoader finderMemberFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102510d = v4Var;
        this.f102511e = b1Var;
        this.f102512f = q3Var;
        this.f102513g = finderMemberFeedLoader;
        this.f102514h = lVar;
        this.f102515i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        v4 v4Var = this.f102510d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102511e;
        s65.q3 q3Var = this.f102512f;
        v4Var.convertOpToReason(b1Var, q3Var);
        this.f102513g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102514h;
        if (lVar != null) {
            lVar.invoke(this.f102515i);
        }
        return oh5.f0.f319900a;
    }
}
