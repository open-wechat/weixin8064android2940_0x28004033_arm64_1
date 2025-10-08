package com.tencent.mm.plugin.fav.ui;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public final class y8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w02.g f95950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r9 f95951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f95952f;

    public y8(w02.g gVar, r9 r9Var, int i16) {
        this.f95950d = gVar;
        this.f95951e = r9Var;
        this.f95952f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        w02.g gVar = this.f95950d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "type %s", Integer.valueOf(gVar.f388165a.field_type));
        long j16 = gVar.f388165a.field_localId;
        r9 r9Var = this.f95951e;
        if (r9Var.f95728s.isEmpty()) {
            List listL = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().L();
            kotlin.jvm.internal.o.f(listL, "getFavLocalIdList(...)");
            r9Var.f95728s = listL;
        }
        if (!r9Var.f95728s.isEmpty()) {
            Iterator it = r9Var.f95728s.iterator();
            i16 = 1;
            while (it.hasNext() && ((Number) it.next()).longValue() != j16) {
                i16++;
            }
        } else {
            i16 = 1;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(gVar.f388165a.field_type);
        if (r9Var.f95728s.isEmpty()) {
            i16 = this.f95952f;
        }
        objArr[1] = Integer.valueOf(i16);
        g0Var.c(12746, objArr);
    }
}
