package com.tencent.mm.plugin.finder.feed;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class oy implements ey {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qy f102823a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l75.a f102824b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.f f102825c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f102826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f102827e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f102828f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f102829g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CopyOnWriteArrayList f102830h;

    public oy(qy qyVar, l75.a aVar, com.tencent.mm.plugin.finder.feed.model.f fVar, int i16, boolean z16, boolean z17, List list, CopyOnWriteArrayList copyOnWriteArrayList) {
        this.f102823a = qyVar;
        this.f102824b = aVar;
        this.f102825c = fVar;
        this.f102826d = i16;
        this.f102827e = z16;
        this.f102828f = z17;
        this.f102829g = list;
        this.f102830h = copyOnWriteArrayList;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void a(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        qy.b(this.f102823a, "requestRefresh_onPoiRequest_" + type);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void b(boolean z16) {
        qy qyVar = this.f102823a;
        qyVar.f103015b.T0(-3);
        oh5.l lVarC3 = qyVar.d().C3();
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "requestRefresh hasLocationPermission=" + z16 + ",fragmentVisible=" + qyVar.f103024k + ",location=" + lVarC3, null);
        if (z16) {
            if (((Number) lVarC3.f319907d).floatValue() == 0.0f) {
                if (((Number) lVarC3.f319908e).floatValue() == 0.0f) {
                    qy qyVar2 = this.f102823a;
                    if (qyVar2.f103021h) {
                        com.tencent.mm.sdk.platformtools.m2.j(qyVar2.f103019f, "requestRefresh isRequestingLbs", null);
                        return;
                    } else {
                        qyVar2.f103021h = true;
                        ah0.v.K("LbsPresenter_requestLbs", true, new ny(qyVar2, this.f102824b, this.f102825c, this.f102827e, this.f102828f, this.f102829g, this.f102830h));
                        return;
                    }
                }
            }
        }
        this.f102823a.k(this.f102824b, this.f102825c, this.f102826d, this.f102827e, this.f102828f, this.f102829g, this.f102830h);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void c(cy type) {
        kotlin.jvm.internal.o.g(type, "type");
        com.tencent.mm.sdk.platformtools.m2.j(this.f102823a.f103019f, "requestRefresh onFrozen type=" + type, null);
        qy.g(this.f102823a, "requestRefresh", -3, ay.f100440e, type == cy.f100656d ? sf2.h5.f355388d : sf2.h5.f355389e, 0L, 16, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ey
    public void d(zx forbiddenReason) {
        kotlin.jvm.internal.o.g(forbiddenReason, "forbiddenReason");
        qy.g(this.f102823a, "requestLbsNoPermission", -4, ay.f100440e, forbiddenReason.i(), 0L, 16, null);
    }
}
