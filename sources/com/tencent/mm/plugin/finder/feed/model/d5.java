package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e5 f101907d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f101908e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f101909f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f101910g;

    /* renamed from: h */
    public final /* synthetic */ IResponse f101911h;

    /* renamed from: i */
    public final /* synthetic */ FinderMemberQAFeedLoader f101912i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(e5 e5Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, di5.l lVar, IResponse iResponse, FinderMemberQAFeedLoader finderMemberQAFeedLoader) {
        super(0);
        this.f101907d = e5Var;
        this.f101908e = b1Var;
        this.f101909f = q3Var;
        this.f101910g = lVar;
        this.f101911h = iResponse;
        this.f101912i = finderMemberQAFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        e5 e5Var = this.f101907d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f101908e;
        s65.q3 q3Var = this.f101909f;
        e5Var.convertOpToReason(b1Var, q3Var);
        IResponse iResponse = this.f101911h;
        di5.l lVar = this.f101910g;
        if (lVar != null) {
            lVar.invoke(iResponse);
        }
        FinderMemberQAFeedLoader finderMemberQAFeedLoader = this.f101912i;
        finderMemberQAFeedLoader.getDispatcher().g(q3Var);
        di5.l lVar2 = finderMemberQAFeedLoader.f101659n;
        if (lVar2 != null) {
            lVar2.invoke(iResponse);
        }
        return oh5.f0.f319900a;
    }
}
