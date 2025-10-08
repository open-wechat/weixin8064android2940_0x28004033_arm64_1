package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ei extends co2.h {

    /* renamed from: b */
    public final /* synthetic */ ki f126245b;

    public ei(ki kiVar) {
        this.f126245b = kiVar;
    }

    @Override // co2.i
    public void b(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        Iterator it = this.f126245b.f126904f.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(false, false, 0);
        }
    }

    @Override // co2.i
    public void c(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        Iterator it = this.f126245b.f126904f.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).f();
        }
    }

    @Override // co2.i
    public void d(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        Iterator it = this.f126245b.f126904f.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(true, false, 0);
        }
    }

    @Override // co2.i
    public void e(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        Iterator it = this.f126245b.f126904f.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).d();
        }
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        for (w65.d dVar : this.f126245b.f126904f) {
            float f17 = 1.0f;
            float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / (layout.getBorderClose() - layout.getBorderExpand());
            if (borderExpand < 0.0f) {
                borderExpand = 0.0f;
            }
            if (borderExpand <= 1.0f) {
                f17 = borderExpand;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HalfScreenDrawerUIC", "onTranslationChange translation: " + f16 + " percent: " + f17, null);
            dVar.a(f17);
        }
    }
}
