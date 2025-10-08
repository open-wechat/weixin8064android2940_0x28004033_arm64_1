package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y5 f102587d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f102588e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f102589f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderPoiRelateLoader f102590g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f102591h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f102592i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(y5 y5Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderPoiRelateLoader finderPoiRelateLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102587d = y5Var;
        this.f102588e = b1Var;
        this.f102589f = q3Var;
        this.f102590g = finderPoiRelateLoader;
        this.f102591h = lVar;
        this.f102592i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        y5 y5Var = this.f102587d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f102588e;
        s65.q3 q3Var = this.f102589f;
        y5Var.convertOpToReason(b1Var, q3Var);
        this.f102590g.getDispatcher().g(q3Var);
        di5.l lVar = this.f102591h;
        if (lVar != null) {
            lVar.invoke(this.f102592i);
        }
        return oh5.f0.f319900a;
    }
}
