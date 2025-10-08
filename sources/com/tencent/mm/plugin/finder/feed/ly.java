package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class ly implements ey {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f101475a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f101476b;

    public ly(qy qyVar, boolean z16) {
        this.f101475a = qyVar;
        this.f101476b = z16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void a(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        qy.b(this.f101475a, "requestLoadMore_onPoiRequest_" + type);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void b(boolean z16) {
        qy qyVar = this.f101475a;
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "requestLoadMore hasLocationPermission=" + z16, null);
        qyVar.f103015b.T0(-3);
        qyVar.f103018e.requestLoadMore(this.f101476b);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void c(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.sdk.platformtools.m2.j(this.f101475a.f103019f, "requestLoadMore onFrozen type=" + type, null);
        qy.g(this.f101475a, "requestLoadMore", -3, ay.f100439d, type == cy.f100656d ? sf2.h5.f355388d : sf2.h5.f355389e, 0L, 16, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void d(zx forbiddenReason) {
        kotlin.jvm.internal.o.g(forbiddenReason, "forbiddenReason");
        qy.g(this.f101475a, "requestLoadMoreNoPermission", -4, ay.f100439d, forbiddenReason.i(), 0L, 16, null);
    }
}
