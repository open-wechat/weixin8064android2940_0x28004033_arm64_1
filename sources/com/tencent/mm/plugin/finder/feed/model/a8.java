package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class a8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b8 f101831d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.b1 f101832e;

    /* renamed from: f */
    public final /* synthetic */ s65.q3 f101833f;

    /* renamed from: g */
    public final /* synthetic */ FinderSelfHistoryLoader f101834g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f101835h;

    /* renamed from: i */
    public final /* synthetic */ IResponse f101836i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(b8 b8Var, com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var, s65.q3 q3Var, FinderSelfHistoryLoader finderSelfHistoryLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f101831d = b8Var;
        this.f101832e = b1Var;
        this.f101833f = q3Var;
        this.f101834g = finderSelfHistoryLoader;
        this.f101835h = lVar;
        this.f101836i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        b8 b8Var = this.f101831d;
        com.tencent.mm.plugin.finder.feed.model.internal.b1 b1Var = this.f101832e;
        s65.q3 q3Var = this.f101833f;
        b8Var.convertOpToReason(b1Var, q3Var);
        this.f101834g.getDispatcher().g(q3Var);
        di5.l lVar = this.f101835h;
        if (lVar != null) {
            lVar.invoke(this.f101836i);
        }
        return oh5.f0.f319900a;
    }
}
