package com.tencent.mm.plugin.finder.drama.detail;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.x1;
import java.util.Iterator;
import ph5.c1;

/* loaded from: classes2.dex */
public final class o extends co2.h {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f99489b;

    public o(s sVar) {
        this.f99489b = sVar;
    }

    @Override // co2.i
    public void b(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        Iterator it = this.f99489b.f99500m.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(false, false, 0);
        }
    }

    @Override // co2.i
    public void d(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        s sVar = this.f99489b;
        Iterator it = sVar.f99500m.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(true, false, 0);
        }
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.MainUI;
        ((kq1.a) vVar).qc(50245, "page_in", x1.f230685a.a(sVar.getContext(), c1.j(new oh5.l("page_name", "native_drama_collection_page"), new oh5.l("feed_id", ah0.v.t(sVar.f99495e)), new oh5.l("native_drama_id", ah0.v.t(sVar.f99494d)), new oh5.l("comment_scene", 357))), 25496);
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        for (w65.d dVar : this.f99489b.f99500m) {
            float f17 = 1.0f;
            float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / (layout.getBorderClose() - layout.getBorderExpand());
            if (borderExpand < 0.0f) {
                borderExpand = 0.0f;
            }
            if (borderExpand <= 1.0f) {
                f17 = borderExpand;
            }
            m2.j("FinderNativeDramaDramaUIC", "onTranslationChange translation: " + f16 + " percent: " + f17, null);
            dVar.a(f17);
        }
    }
}
