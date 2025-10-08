package com.tencent.mm.plugin.listener;

import com.tencent.mm.plugin.finder.view.ho;
import com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener;
import com.tencent.mm.sdk.platformtools.m2;
import cp.a;
import kotlin.Metadata;
import w65.d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/listener/FinderLiteAppHalfDrawListener;", "Lcom/tencent/mm/plugin/lite/api/LiteAppHalfScreenStatusChangeListener;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FinderLiteAppHalfDrawListener extends LiteAppHalfScreenStatusChangeListener {

    /* renamed from: f, reason: collision with root package name */
    public final d f134910f;

    public FinderLiteAppHalfDrawListener(d dVar) {
        super(Boolean.TRUE);
        this.f134910f = dVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void b() {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onCloseAnimEnd", null);
        d dVar = this.f134910f;
        if (dVar != null) {
            dVar.c(false, false, 0);
        }
        a.f204707a = false;
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void c() {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onCloseAnimStart", null);
        d dVar = this.f134910f;
        if (dVar != null) {
            dVar.c(false, true, 0);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void d() {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onFullScreenAnimEnd", null);
        d dVar = this.f134910f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.j();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void e(int i16, int i17) {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onHeightChanged currentHeight: " + i16 + ", baseHeight: " + i17, null);
        if (i16 > i17 || i16 <= 0) {
            return;
        }
        float f16 = 1 - ((i16 * 1.0f) / i17);
        d dVar = this.f134910f;
        if (dVar != null) {
            dVar.a(f16);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void f() {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onOpenAnimEnd", null);
        d dVar = this.f134910f;
        if (dVar != null) {
            dVar.c(true, false, 0);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void g() {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onOpenAnimStart", null);
        d dVar = this.f134910f;
        if (dVar != null) {
            dVar.c(true, true, 0);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void h() {
        d dVar = this.f134910f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.m();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void i() {
        d dVar = this.f134910f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.e();
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.LiteAppHalfScreenStatusChangeListener
    public void l() {
        m2.j("Finder.FinderLiteAppHalfDrawListener", "onResumeHalfScreenAnimStart", null);
        d dVar = this.f134910f;
        ho hoVar = dVar instanceof ho ? (ho) dVar : null;
        if (hoVar != null) {
            hoVar.i();
        }
    }
}
