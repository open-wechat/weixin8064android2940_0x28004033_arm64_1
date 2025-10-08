package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class i9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j9 f102084d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102085e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102086f;

    /* renamed from: g */
    public final /* synthetic */ FinderTopicFeedLoader f102087g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102088h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102089i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9(j9 j9Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderTopicFeedLoader finderTopicFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102084d = j9Var;
        this.f102085e = b1Var;
        this.f102086f = q3Var;
        this.f102087g = finderTopicFeedLoader;
        this.f102088h = lVar;
        this.f102089i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        j9 j9Var = this.f102084d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102085e;
        s65.q3 q3Var = this.f102086f;
        j9Var.convertOpToReason(b1Var, q3Var);
        this.f102087g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102088h;
        if (lVar != null) {
            lVar.invoke(this.f102089i);
        }
        return oh5.f0.f319900a;
    }
}
