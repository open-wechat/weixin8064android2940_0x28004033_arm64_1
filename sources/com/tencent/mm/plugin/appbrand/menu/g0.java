package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.j9;
import com.tencent.mm.plugin.appbrand.k9;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f80992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f80993e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j9 f80994f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f80995g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f80996h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f80997i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f80998m;

    public g0(i0 i0Var, AtomicBoolean atomicBoolean, Context context, j9 j9Var, int i16, int i17, int i18, boolean z16) {
        this.f80992d = atomicBoolean;
        this.f80993e = context;
        this.f80994f = j9Var;
        this.f80995g = i16;
        this.f80996h = i17;
        this.f80997i = i18;
        this.f80998m = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int i16 = this.f80995g;
        Context context = this.f80993e;
        j9 j9Var = this.f80994f;
        boolean zA = k9.a(context, j9Var, i16, false);
        AtomicBoolean atomicBoolean = this.f80992d;
        atomicBoolean.set(zA);
        if (atomicBoolean.get()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(443L, 1L, 1L, false);
        }
        if (context == null || !atomicBoolean.get()) {
            return;
        }
        m90.h hVar = (m90.h) bv4.n0.c(m90.h.class);
        Context context2 = this.f80993e;
        int i17 = this.f80996h;
        int i18 = this.f80997i;
        boolean z16 = this.f80998m;
        String str = j9Var.f74066d;
        ((l90.e) hVar).getClass();
        qi1.d.h(context2, i17, i18, z16, str, true);
    }
}
