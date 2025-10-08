package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class xv extends co2.h {

    /* renamed from: b */
    public final /* synthetic */ FinderProfileDrawerUIC f128335b;

    public xv(FinderProfileDrawerUIC finderProfileDrawerUIC) {
        this.f128335b = finderProfileDrawerUIC;
    }

    @Override // co2.i
    public void b(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        FinderProfileDrawerUIC finderProfileDrawerUIC = this.f128335b;
        finderProfileDrawerUIC.f125615n = false;
        finderProfileDrawerUIC.E3(true);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).t4(finderProfileDrawerUIC.f125608d);
        Iterator it = finderProfileDrawerUIC.f125618q.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(false, false, 0);
        }
        Activity context = finderProfileDrawerUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nz nzVar = (nz) zVar.a((AppCompatActivity) context).e(nz.class);
        if (nzVar == null) {
            return;
        }
        nzVar.f127233e = false;
    }

    @Override // co2.i
    public void d(bo2.q layout) {
        kotlin.jvm.internal.o.g(layout, "layout");
        FinderProfileDrawerUIC finderProfileDrawerUIC = this.f128335b;
        finderProfileDrawerUIC.f125615n = true;
        finderProfileDrawerUIC.E3(false);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(finderProfileDrawerUIC.f125608d);
        Iterator it = finderProfileDrawerUIC.f125618q.iterator();
        while (it.hasNext()) {
            ((w65.d) it.next()).c(true, false, 0);
        }
        Activity context = finderProfileDrawerUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        nz nzVar = (nz) zVar.a((AppCompatActivity) context).e(nz.class);
        if (nzVar == null) {
            return;
        }
        nzVar.f127233e = true;
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        for (w65.d dVar : this.f128335b.f125618q) {
            float f17 = 1.0f;
            float borderExpand = ((f16 - layout.getBorderExpand()) * 1.0f) / (layout.getBorderClose() - layout.getBorderExpand());
            if (borderExpand < 0.0f) {
                borderExpand = 0.0f;
            }
            if (borderExpand <= 1.0f) {
                f17 = borderExpand;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderProfileDrawerUIC", "onTranslationChange translation: " + f16 + " percent: " + f17, null);
            dVar.a(f17);
        }
    }
}
