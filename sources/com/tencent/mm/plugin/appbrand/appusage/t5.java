package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class t5 {
    public t5(kotlin.jvm.internal.i iVar) {
    }

    public static void a(t5 t5Var, int i16, int i17, u5 u5Var, int i18, Object obj) {
        w2 w2Var;
        if ((i18 & 1) != 0) {
            i16 = 5;
        }
        int i19 = (i18 & 2) != 0 ? 0 : i17;
        if ((i18 & 4) != 0) {
            u5Var = null;
        }
        t5Var.getClass();
        if (i16 == 2 || i16 == 7 || i16 == 8) {
            long jLongValue = 0;
            try {
                Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COLLECTION_LIST_FETCH_NEXT_TIME_SEC_LONG, 0L);
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) objM).longValue();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCollectionModifyQueue[collection].FetchStarListLogic", "fetchListFromServer checkFrequency by configStg fail, e=" + e16, null);
            }
            if (jLongValue > x8.i1()) {
                if (u5Var == null || (w2Var = (w2) h9.Ma(w2.class)) == null) {
                    return;
                }
                w2Var.doNotify("batch", 3, null);
                return;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COLLECTION_LIST_FETCH_NEXT_TIME_SEC_LONG, Long.valueOf(x8.i1() + v5.f72194b));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionModifyQueue[collection].FetchStarListLogic", "fetchList reason=" + i16 + ", prescene=" + i19, null);
        boolean z16 = x8.f182599a;
        new k3(i16, i19, 2, Integer.MAX_VALUE, 0, "", null, null, "").j().H(new s5(u5Var, i16, System.currentTimeMillis()));
    }
}
