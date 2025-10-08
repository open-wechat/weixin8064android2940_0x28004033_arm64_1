package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.appbrand.config.HeightInfo;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderWeAppHalfScreenScListener;", "Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenStatusChangeListener;", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FinderWeAppHalfScreenScListener extends WeAppHalfScreenStatusChangeListener {

    /* renamed from: f, reason: collision with root package name */
    public w65.d f123682f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f123683g;

    public FinderWeAppHalfScreenScListener(boolean z16, w65.d dVar) {
        super(z16);
        this.f123682f = dVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void b() {
        w65.d dVar = this.f123682f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.j();
        }
        this.f123683g = true;
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onEnterFullScreen...", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void c() {
        if (this.f123683g) {
            this.f123683g = false;
            w65.d dVar = this.f123682f;
            ho hoVar = dVar instanceof ho ? (ho) dVar : null;
            if (hoVar != null) {
                hoVar.i();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onEnterHalfScreen...", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void d(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onHalfScreenClose... isAnimationBegin=" + z16, null);
        w65.d dVar = this.f123682f;
        if (dVar != null) {
            dVar.c(false, z16, 0);
        }
        if (z16) {
            return;
        }
        cp.a.f204708b = false;
        w65.d dVar2 = this.f123682f;
        if (dVar2 != null) {
            dVar2.b();
        }
        this.f123682f = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onHalfScreenOpen... isAnimationBegin=" + z16, null);
        w65.d dVar = this.f123682f;
        if (dVar != null) {
            dVar.c(true, z16, 0);
        }
        cp.a.f204708b = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onHalfScreenPause...", null);
        w65.d dVar = this.f123682f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.m();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void g() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onHalfScreenResume...", null);
        w65.d dVar = this.f123682f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.e();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void h(HeightInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        int i16 = info.f72971d;
        int i17 = info.f72972e;
        if (i16 > i17) {
            return;
        }
        float f16 = 1 - ((i16 * 1.0f) / i17);
        w65.d dVar = this.f123682f;
        if (dVar != null) {
            dVar.a(f16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderWeAppHalfScreenScListener", "onHeightChanged " + info + " percent\uff1a" + f16, null);
    }
}
