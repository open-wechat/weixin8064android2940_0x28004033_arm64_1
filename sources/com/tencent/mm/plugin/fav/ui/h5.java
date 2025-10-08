package com.tencent.mm.plugin.fav.ui;

import java.util.Iterator;

/* loaded from: classes13.dex */
public class h5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w02.g f95492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i5 f95494f;

    public h5(i5 i5Var, w02.g gVar, int i16) {
        this.f95494f = i5Var;
        this.f95492d = gVar;
        this.f95493e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        w02.g gVar = this.f95492d;
        int i17 = gVar.f388165a.field_type;
        long j16 = gVar.f388165a.field_localId;
        i5 i5Var = this.f95494f;
        if (i5Var.f95513d.F.size() == 0) {
            i5Var.f95513d.F = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().L();
        }
        if (i5Var.f95513d.F.size() != 0) {
            Iterator it = i5Var.f95513d.F.iterator();
            i16 = 1;
            while (it.hasNext() && ((Long) it.next()).longValue() != j16) {
                i16++;
            }
        } else {
            i16 = 1;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i18 = 3;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(gVar.f388165a.field_type);
        FavSearchUI favSearchUI = i5Var.f95513d;
        int size = favSearchUI.f94864x.size();
        int size2 = favSearchUI.f94865y.size();
        int size3 = favSearchUI.f94866z.size();
        if (size == 0 && size2 == 0 && size3 > 0) {
            i18 = 2;
        } else if (size != 0 || size2 <= 0 || size3 != 0) {
            i18 = (size > 0 && size2 == 0 && size3 == 0) ? 1 : 4;
        }
        objArr[1] = Integer.valueOf(i18);
        if (i5Var.f95513d.F.size() == 0) {
            i16 = this.f95493e;
        }
        objArr[2] = Integer.valueOf(i16);
        g0Var.c(12746, objArr);
    }
}
