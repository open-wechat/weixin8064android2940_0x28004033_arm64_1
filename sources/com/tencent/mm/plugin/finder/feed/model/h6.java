package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i6 f102048d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102049e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f102050f;

    /* renamed from: g */
    public final /* synthetic */ FinderProfileDraftLoader f102051g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f102052h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f102053i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(i6 i6Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderProfileDraftLoader finderProfileDraftLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102048d = i6Var;
        this.f102049e = b1Var;
        this.f102050f = q3Var;
        this.f102051g = finderProfileDraftLoader;
        this.f102052h = lVar;
        this.f102053i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        i6 i6Var = this.f102048d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102049e;
        s65.q3 q3Var = this.f102050f;
        i6Var.convertOpToReason(b1Var, q3Var);
        this.f102051g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102052h;
        if (lVar != null) {
            lVar.invoke(this.f102053i);
        }
        return oh5.f0.f319900a;
    }
}
