package com.tencent.mm.plugin.fav.ui;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w02.g f94971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f94972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d2 f94973f;

    public c2(d2 d2Var, w02.g gVar, int i16) {
        this.f94973f = d2Var;
        this.f94971d = gVar;
        this.f94972e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        w02.g gVar = this.f94971d;
        int i17 = gVar.f388165a.field_type;
        long j16 = gVar.f388165a.field_localId;
        d2 d2Var = this.f94973f;
        if (d2Var.f94990d.f94800x.size() == 0) {
            d2Var.f94990d.f94800x = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().L();
        }
        if (d2Var.f94990d.f94800x.size() != 0) {
            Iterator it = d2Var.f94990d.f94800x.iterator();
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
        FavFilterUI favFilterUI = d2Var.f94990d;
        int size = ((LinkedList) favFilterUI.f94796t).size();
        int size2 = ((LinkedList) favFilterUI.f94797u).size();
        int size3 = ((LinkedList) favFilterUI.f94798v).size();
        if (size == 0 && size2 == 0 && size3 > 0) {
            i18 = 2;
        } else if (size != 0 || size2 <= 0 || size3 != 0) {
            i18 = (size > 0 && size2 == 0 && size3 == 0) ? 1 : 4;
        }
        objArr[1] = Integer.valueOf(i18);
        if (d2Var.f94990d.f94800x.size() == 0) {
            i16 = this.f94972e;
        }
        objArr[2] = Integer.valueOf(i16);
        g0Var.c(12746, objArr);
    }
}
