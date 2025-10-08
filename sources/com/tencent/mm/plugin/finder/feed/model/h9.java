package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j9 f102063d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102064e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102065f;

    /* renamed from: g */
    public final /* synthetic */ FinderTopicFeedLoader f102066g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102067h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102068i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(j9 j9Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderTopicFeedLoader finderTopicFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102063d = j9Var;
        this.f102064e = b1Var;
        this.f102065f = q3Var;
        this.f102066g = finderTopicFeedLoader;
        this.f102067h = lVar;
        this.f102068i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        j9 j9Var = this.f102063d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102064e;
        s65.q3 q3Var = this.f102065f;
        j9Var.convertOpToReason(b1Var, q3Var);
        com.tencent.mm.plugin.finder.feed.model.internal.j0.f(this.f102066g.getDispatcher(), q3Var, false, 2, null);
        di5.l lVar = this.f102067h;
        if (lVar != null) {
            lVar.invoke(this.f102068i);
        }
        return oh5.f0.f319900a;
    }
}
