package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f101942d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f101943e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f101944f;

    /* renamed from: g */
    public final /* synthetic */ FinderFavFeedLoader f101945g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f101946h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f101947i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderFavFeedLoader finderFavFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f101942d = f1Var;
        this.f101943e = b1Var;
        this.f101944f = q3Var;
        this.f101945g = finderFavFeedLoader;
        this.f101946h = lVar;
        this.f101947i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        f1 f1Var = this.f101942d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f101943e;
        s65.q3 q3Var = this.f101944f;
        f1Var.convertOpToReason(b1Var, q3Var);
        this.f101945g.getDispatcher().g(q3Var);
        di5.l lVar = this.f101946h;
        if (lVar != null) {
            lVar.invoke(this.f101947i);
        }
        return oh5.f0.f319900a;
    }
}
