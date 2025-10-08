package com.tencent.mm.plugin.fav.ui;

import java.util.List;

/* loaded from: classes7.dex */
public class ab implements Runnable {
    public ab(FavoriteIndexUI favoriteIndexUI) {
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List listN = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().N();
        if (listN != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "initInvalidFavItem getInvalid favitems , size = %d,start time = %s", Integer.valueOf(listN.size()), Long.valueOf(jCurrentTimeMillis));
            if (listN.size() == 0) {
                return;
            }
            int size = listN.size();
            for (int i16 = 0; i16 < size; i16++) {
                vz1.d2 d2Var = (vz1.d2) listN.get(i16);
                ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().c1(d2Var);
                ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Pa().a(d2Var, "", 31, 2);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteIndexUI", "initInvalidFavItem  cost time = %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
