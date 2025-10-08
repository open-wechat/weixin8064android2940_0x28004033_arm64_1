package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import java.util.HashSet;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f95930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f95931e;

    public y(z zVar, boolean z16) {
        this.f95931e = zVar;
        this.f95930d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f95930d;
        z zVar = this.f95931e;
        if (!z16) {
            FavAddQualityStruct favAddQualityStruct = zVar.f95957e;
            if (favAddQualityStruct != null) {
                favAddQualityStruct.f53436j = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavAddService", "no data, send item now, type %d", Integer.valueOf(zVar.f95956d.field_type));
            vz1.d2 d2Var = zVar.f95956d;
            d2Var.field_itemStatus = 9;
            d2Var.field_xml = vz1.d2.O0(d2Var);
            if (vz1.o1.d(zVar.f95956d)) {
                ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().H(zVar.f95956d, new String[0]);
            } else {
                ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().B4(zVar.f95956d);
            }
            ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Mb()).c();
            return;
        }
        FavAddQualityStruct favAddQualityStruct2 = zVar.f95957e;
        if (favAddQualityStruct2 != null) {
            favAddQualityStruct2.f53436j = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavAddService", "has data, check cdn now, type %d", Integer.valueOf(zVar.f95956d.field_type));
        vz1.d2 d2Var2 = zVar.f95956d;
        d2Var2.field_itemStatus = 1;
        d2Var2.field_xml = vz1.d2.O0(d2Var2);
        if (vz1.o1.d(zVar.f95956d)) {
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().H(zVar.f95956d, new String[0]);
        } else {
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().B4(zVar.f95956d);
        }
        long j16 = zVar.f95956d.field_localId;
        HashSet hashSet = vz1.r1.f387431a;
        long jD = vz1.g2.f387336a.d(1);
        vz1.g2.f387341f.put(Long.valueOf(j16), Long.valueOf(jD));
        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[registerLocalIdToSession] localId = " + j16 + ", session = " + jD, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[linkFavAddReport] session = " + jD + ", localId = " + j16, null);
        ((g02.g0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Fa()).I3();
    }
}
