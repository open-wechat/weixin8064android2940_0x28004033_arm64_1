package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u2 f102452d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102453e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102454f;

    /* renamed from: g */
    public final /* synthetic */ FinderHotWordFeedLoader f102455g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102456h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102457i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(u2 u2Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderHotWordFeedLoader finderHotWordFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102452d = u2Var;
        this.f102453e = b1Var;
        this.f102454f = q3Var;
        this.f102455g = finderHotWordFeedLoader;
        this.f102456h = lVar;
        this.f102457i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        u2 u2Var = this.f102452d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102453e;
        s65.q3 q3Var = this.f102454f;
        u2Var.convertOpToReason(b1Var, q3Var);
        com.tencent.mm.plugin.finder.feed.model.internal.j0.f(this.f102455g.getDispatcher(), q3Var, false, 2, null);
        di5.l lVar = this.f102456h;
        if (lVar != null) {
            lVar.invoke(this.f102457i);
        }
        return oh5.f0.f319900a;
    }
}
