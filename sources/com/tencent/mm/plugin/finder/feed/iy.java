package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class iy implements ey {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f101155a;

    public iy(qy qyVar) {
        this.f101155a = qyVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void a(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        qy.b(this.f101155a, "onUserVisibleFocused_onPoiRequest_" + type);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void b(boolean z16) {
        qy qyVar = this.f101155a;
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "onUserVisibleFocused route1 hasLocationPermission=" + z16, null);
        if (z16) {
            qy.a(qyVar);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void c(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        qy qyVar = this.f101155a;
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "onUserVisibleFocused onFrozen type=" + type, null);
        qyVar.l(-3, type == cy.f100656d ? sf2.h5.f355388d : sf2.h5.f355389e);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void d(zx forbiddenReason) {
        kotlin.jvm.internal.o.g(forbiddenReason, "forbiddenReason");
        this.f101155a.l(-4, forbiddenReason.i());
    }
}
