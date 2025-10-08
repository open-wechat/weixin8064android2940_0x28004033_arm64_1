package com.tencent.mm.plugin.finder.search;

import wq4.dm2;

/* loaded from: classes2.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedSearchUI f118282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zo.p0 f118283e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(FinderFeedSearchUI finderFeedSearchUI, zo.p0 p0Var) {
        super(1);
        this.f118282d = finderFeedSearchUI;
        this.f118283e = p0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f118282d.Z6(fVar != null ? fVar.f66520a : 0, fVar != null ? fVar.f66521b : 0, this.f118283e, fVar != null ? (dm2) fVar.f66523d : null);
        return oh5.f0.f319900a;
    }
}
