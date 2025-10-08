package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import java.util.HashMap;
import wq4.bm0;

/* loaded from: classes13.dex */
public abstract class a0 {
    public static void a(vz1.d2 d2Var) {
        d2Var.field_updateTime = System.currentTimeMillis();
        if (!vz1.o1.d(d2Var)) {
            d2Var.field_localId = System.currentTimeMillis();
        }
        c(d2Var);
        vz1.o1.H0(d2Var);
    }

    public static long b(vz1.d2 d2Var, DoFavoriteEvent doFavoriteEvent) {
        String str = doFavoriteEvent.f51437g.f212557a.f410836d.f395709m;
        long j16 = -1;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            vz1.d2 d2VarW6 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().w6(str);
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            if (d2VarW6 != null) {
                bm0 bm0Var = d4Var.f212557a.f410836d;
                d2Var.field_fromUser = bm0Var.f395705f;
                d2Var.field_toUser = bm0Var.f395707h;
                d2Var.field_sourceId = bm0Var.f395709m;
                d2Var.field_sourceCreateTime = bm0Var.f395713q;
                d2Var.field_sourceType = bm0Var.f395703d;
                j16 = d2VarW6.field_localId;
            }
            d4Var.f212557a.f410836d.i(str);
        }
        return j16;
    }

    public static void c(vz1.d2 d2Var) {
        long j16 = d2Var.field_localId;
        HashMap map = (HashMap) vz1.f2.f387329a;
        if (!map.containsKey(Long.valueOf(j16))) {
            map.put(Long.valueOf(j16), Long.valueOf(System.currentTimeMillis()));
        }
        if (d2Var.field_favProto.f410838f.size() > 0) {
            ot4.d.b(new z(d2Var, vz1.g2.f387336a.b()), "AddFavService_copy");
            return;
        }
        FavAddQualityStruct favAddQualityStructB = vz1.g2.f387336a.b();
        if (favAddQualityStructB != null) {
            favAddQualityStructB.f53436j = 0;
        }
        d2Var.field_itemStatus = 9;
        if (vz1.o1.d(d2Var)) {
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().H(d2Var, new String[0]);
        } else {
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().B4(d2Var);
        }
        ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Mb()).c();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c A[PHI: r8
  0x013c: PHI (r8v12 long) = (r8v10 long), (r8v17 long), (r8v20 long) binds: [B:58:0x013a, B:50:0x0120, B:41:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014a A[PHI: r8
  0x014a: PHI (r8v14 long) = (r8v10 long), (r8v11 long), (r8v17 long), (r8v20 long) binds: [B:58:0x013a, B:61:0x0149, B:50:0x0120, B:41:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int d(com.tencent.mm.autogen.events.DoFavoriteEvent r22) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.a0.d(com.tencent.mm.autogen.events.DoFavoriteEvent):int");
    }
}
