package com.tencent.mm.plugin.finder.feed.model.internal;

import s65.q3;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f102122d;

    /* renamed from: e */
    public final /* synthetic */ b1 f102123e;

    /* renamed from: f */
    public final /* synthetic */ q3 f102124f;

    /* renamed from: g */
    public final /* synthetic */ BaseFeedLoader f102125g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102126h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102127i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, b1 b1Var, q3 q3Var, BaseFeedLoader baseFeedLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102122d = hVar;
        this.f102123e = b1Var;
        this.f102124f = q3Var;
        this.f102125g = baseFeedLoader;
        this.f102126h = lVar;
        this.f102127i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f102122d;
        b1 b1Var = this.f102123e;
        q3 q3Var = this.f102124f;
        hVar.convertOpToReason(b1Var, q3Var);
        j0.f(this.f102125g.getDispatcher(), q3Var, false, 2, null);
        di5.l lVar = this.f102126h;
        if (lVar != null) {
            lVar.invoke(this.f102127i);
        }
        return oh5.f0.f319900a;
    }
}
