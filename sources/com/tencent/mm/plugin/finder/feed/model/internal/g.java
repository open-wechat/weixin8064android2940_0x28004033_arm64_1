package com.tencent.mm.plugin.finder.feed.model.internal;

import s65.q3;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f102131d;

    /* renamed from: e */
    public final /* synthetic */ b1 f102132e;

    /* renamed from: f */
    public final /* synthetic */ q3 f102133f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f102134g;

    /* renamed from: h */
    public final /* synthetic */ IResponse f102135h;

    /* renamed from: i */
    public final /* synthetic */ BaseFeedLoader f102136i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, b1 b1Var, q3 q3Var, di5.l lVar, IResponse iResponse, BaseFeedLoader baseFeedLoader) {
        super(0);
        this.f102131d = hVar;
        this.f102132e = b1Var;
        this.f102133f = q3Var;
        this.f102134g = lVar;
        this.f102135h = iResponse;
        this.f102136i = baseFeedLoader;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f102131d;
        b1 b1Var = this.f102132e;
        q3 q3Var = this.f102133f;
        hVar.convertOpToReason(b1Var, q3Var);
        di5.l lVar = this.f102134g;
        if (lVar != null) {
            lVar.invoke(this.f102135h);
        }
        this.f102136i.getDispatcher().g(q3Var);
        return oh5.f0.f319900a;
    }
}
