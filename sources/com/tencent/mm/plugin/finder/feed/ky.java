package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class ky implements ey {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f101364a;

    public ky(qy qyVar) {
        this.f101364a = qyVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void a(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.sdk.platformtools.m2.j(this.f101364a.f103019f, "request init onPoiRequest type=" + type, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void b(boolean z16) {
        qy qyVar = this.f101364a;
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "request init route1,hasLocationPermission=" + z16, null);
        BaseFeedLoader.requestInit$default(qyVar.f103018e, false, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void c(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        qy qyVar = this.f101364a;
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "request init onPoiPageRequest type=" + type, null);
        qyVar.l(-3, type == cy.f100656d ? sf2.h5.f355388d : sf2.h5.f355389e);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void d(zx forbiddenReason) {
        kotlin.jvm.internal.o.g(forbiddenReason, "forbiddenReason");
        this.f101364a.l(-4, forbiddenReason.i());
    }
}
