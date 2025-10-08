package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class bd {

    /* renamed from: a, reason: collision with root package name */
    public w65.d f125857a;

    public bd(w65.d dVar) {
        this.f125857a = dVar;
    }

    public final void a(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedFlutterContainerState", "onHalfScreenClose... isAnimationBegin=" + z16, null);
        w65.d dVar = this.f125857a;
        if (dVar != null) {
            dVar.c(false, z16, 0);
        }
        if (z16) {
            return;
        }
        w65.d dVar2 = this.f125857a;
        if (dVar2 != null) {
            dVar2.b();
        }
        this.f125857a = null;
    }

    public final void b(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedFlutterContainerState", "onHalfScreenOpen... isAnimationBegin=" + z16, null);
        w65.d dVar = this.f125857a;
        if (dVar != null) {
            dVar.c(true, z16, 0);
        }
    }

    public final void c(float f16) {
        if (f16 > 1.0f || f16 < 0.0f) {
            return;
        }
        w65.d dVar = this.f125857a;
        if (dVar != null) {
            dVar.a(f16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedFlutterContainerState", "onHeightChanged percent\uff1a" + f16, null);
    }
}
