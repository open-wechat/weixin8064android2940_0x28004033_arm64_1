package com.tencent.mm.plugin.finder.feed.model.internal;

/* loaded from: classes2.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f102187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f102188e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f102189f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f102190g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, com.tencent.mm.modelbase.f fVar, Object obj, n0 n0Var) {
        super(0);
        this.f102187d = xVar;
        this.f102188e = fVar;
        this.f102189f = obj;
        this.f102190g = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f102187d;
        com.tencent.mm.modelbase.f fVar = this.f102188e;
        IResponse iResponseDealOnSceneEnd = xVar.dealOnSceneEnd(fVar.f66520a, fVar.f66521b, fVar.f66522c, (com.tencent.mm.modelbase.i) this.f102189f, fVar.f66523d);
        if (iResponseDealOnSceneEnd != null) {
            this.f102190g.onFetchDone(iResponseDealOnSceneEnd);
        }
        return oh5.f0.f319900a;
    }
}
