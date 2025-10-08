package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f101987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f101988e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f101989f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLbsLoader f101990g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f101991h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f101992i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(g3 g3Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderLbsLoader finderLbsLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f101987d = g3Var;
        this.f101988e = b1Var;
        this.f101989f = q3Var;
        this.f101990g = finderLbsLoader;
        this.f101991h = lVar;
        this.f101992i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        g3 g3Var = this.f101987d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f101988e;
        s65.q3 q3Var = this.f101989f;
        g3Var.convertOpToReason(b1Var, q3Var);
        this.f101990g.getDispatcher().g(q3Var);
        di5.l lVar = this.f101991h;
        if (lVar != null) {
            lVar.invoke(this.f101992i);
        }
        return oh5.f0.f319900a;
    }
}
