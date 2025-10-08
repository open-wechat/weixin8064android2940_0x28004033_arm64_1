package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o3 f102336d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102337e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102338f;

    /* renamed from: g */
    public final /* synthetic */ FinderLbsStreamFeedLoader f102339g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102340h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102341i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(o3 o3Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderLbsStreamFeedLoader finderLbsStreamFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102336d = o3Var;
        this.f102337e = b1Var;
        this.f102338f = q3Var;
        this.f102339g = finderLbsStreamFeedLoader;
        this.f102340h = lVar;
        this.f102341i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        o3 o3Var = this.f102336d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102337e;
        s65.q3 q3Var = this.f102338f;
        o3Var.convertOpToReason(b1Var, q3Var);
        this.f102339g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102340h;
        if (lVar != null) {
            lVar.invoke(this.f102341i);
        }
        return oh5.f0.f319900a;
    }
}
