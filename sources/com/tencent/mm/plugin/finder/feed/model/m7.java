package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class m7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n7 f102308d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102309e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102310f;

    /* renamed from: g */
    public final /* synthetic */ FinderRecommendReasonLoader f102311g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102312h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102313i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(n7 n7Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderRecommendReasonLoader finderRecommendReasonLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102308d = n7Var;
        this.f102309e = b1Var;
        this.f102310f = q3Var;
        this.f102311g = finderRecommendReasonLoader;
        this.f102312h = lVar;
        this.f102313i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        n7 n7Var = this.f102308d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102309e;
        s65.q3 q3Var = this.f102310f;
        n7Var.convertOpToReason(b1Var, q3Var);
        this.f102311g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102312h;
        if (lVar != null) {
            lVar.invoke(this.f102313i);
        }
        return oh5.f0.f319900a;
    }
}
