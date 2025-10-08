package com.tencent.mm.ui;

import android.util.SparseArray;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class z2 implements h3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l3 f199304a;

    public z2(l3 l3Var) {
        this.f199304a = l3Var;
    }

    @Override // com.tencent.mm.ui.h3
    public void a() {
        boolean z16;
        l3 l3Var = this.f199304a;
        for (f3 f3Var : l3Var.f195896g.values()) {
            if (f3Var != null && f3Var.f195456b != 5) {
                z16 = false;
                break;
            } else if (f3Var == null) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        if (z16) {
            HashSet hashSet = new HashSet(l3Var.f195896g.size());
            Iterator it = l3Var.f195896g.values().iterator();
            while (it.hasNext()) {
                hashSet.add(((f3) it.next()).f195455a);
            }
            com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "newcursor all event is delete, event:%s", Integer.valueOf(l3Var.f195896g.size()));
            l3Var.f195895f.f439830a.S0(hashSet.toArray(), null);
        } else if (l3Var.f195896g.containsKey(null)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            l3Var.r(l3Var.h(l3Var.f()), true, false);
            com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "cache unuseful,reset cursor,last : %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } else {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            SparseArray[] sparseArrayArrP = l3Var.p();
            SparseArray[] sparseArrayArrW = l3Var.w(new HashSet(l3Var.f195896g.values()), sparseArrayArrP);
            int length = sparseArrayArrP.length;
            if (length > 1) {
                for (int i16 = 0; i16 < length; i16++) {
                    com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "newcursor %d  refreshPosistion last :%d, oldpos size is %d ,newpos size is %d  ", Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), Integer.valueOf(sparseArrayArrP[i16].size()), Integer.valueOf(sparseArrayArrW[i16].size()));
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "newcursor refreshPosistion last :%d, oldpos size is %d ,newpos size is %d  ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), Integer.valueOf(sparseArrayArrP[0].size()), Integer.valueOf(sparseArrayArrW[0].size()));
            }
            for (f3 f3Var2 : l3Var.f195896g.values()) {
                if (f3Var2 != null) {
                    Object obj = f3Var2.f195457c;
                    Object obj2 = f3Var2.f195455a;
                    if (obj != null) {
                        com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "newcursor notify cache update : key : %s ", obj2);
                    }
                    l3Var.f195895f.f439830a.S0(obj2, (yu4.a) f3Var2.f195457c);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e(l3Var.f195893d, "newcursor event is null ! ", null);
                }
            }
            SparseArray[] sparseArrayArrT1 = l3Var.f195895f.f439830a.t1();
            for (int i17 = 0; i17 < sparseArrayArrT1.length; i17++) {
                sparseArrayArrT1[i17].clear();
                for (int i18 = 0; i18 < sparseArrayArrW[i17].size(); i18++) {
                    sparseArrayArrT1[i17].put(i18, sparseArrayArrW[i17].get(i18));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(l3Var.f195893d, "newcursor after resort new pos size:%d, event:%s", Integer.valueOf(l3Var.f195895f.f439830a.t1()[0].size()), Integer.valueOf(l3Var.f195896g.size()));
        }
        l3Var.f195896g.clear();
    }
}
