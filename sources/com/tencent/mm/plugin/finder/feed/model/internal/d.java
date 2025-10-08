package com.tencent.mm.plugin.finder.feed.model.internal;

import s65.q3;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f102103d;

    /* renamed from: e */
    public final /* synthetic */ b1 f102104e;

    /* renamed from: f */
    public final /* synthetic */ q3 f102105f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f102106g;

    /* renamed from: h */
    public final /* synthetic */ IResponse f102107h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, b1 b1Var, q3 q3Var, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f102103d = hVar;
        this.f102104e = b1Var;
        this.f102105f = q3Var;
        this.f102106g = lVar;
        this.f102107h = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        this.f102103d.convertOpToReason(this.f102104e, this.f102105f);
        di5.l lVar = this.f102106g;
        if (lVar != null) {
            lVar.invoke(this.f102107h);
        }
        return oh5.f0.f319900a;
    }
}
