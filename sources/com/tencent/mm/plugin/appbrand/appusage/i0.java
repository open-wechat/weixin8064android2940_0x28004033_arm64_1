package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.aj3;
import wq4.e17;
import wq4.v20;
import wq4.w20;

/* loaded from: classes8.dex */
public class i0 extends j3 {
    public i0(int i16, String str) {
        super(i16, str, new e17());
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        String str2;
        LinkedList linkedList;
        LinkedList linkedList2;
        aj3 aj3Var = (aj3) fVar;
        if (rg0.j1.a()) {
            j0.f72068g = false;
            if (aj3Var == null) {
                str2 = "resp null";
            } else {
                v20 v20Var = aj3Var.f394832e;
                if (v20Var == null) {
                    str2 = "commuse_appinfo null";
                } else {
                    LinkedList linkedList3 = v20Var.f412165d;
                    str2 = (linkedList3 == null || linkedList3.size() == 0) ? "common_use null" : aj3Var.f394832e.f412166e == null ? "commuse_config null" : "";
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "onCgiBack, errType %d, errCode %d, errMsg %s, resp %s", Integer.valueOf(i16), Integer.valueOf(i17), str, str2);
            long jI1 = x8.i1();
            if (i16 == 0 && i17 == 0 && aj3Var != null) {
                v20 v20Var2 = aj3Var.f394832e;
                if (v20Var2 == null || (linkedList2 = v20Var2.f412165d) == null || linkedList2.size() <= 0) {
                    v20 v20Var3 = aj3Var.f394832e;
                    if (v20Var3 == null || !((linkedList = v20Var3.f412165d) == null || linkedList.size() == 0)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "fetch common used data fail", null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "clean common used data", null);
                        ((l0) h9.Ma(l0.class)).x0(null, 0L, true, 3, null);
                        j0.a(null);
                    }
                } else {
                    w20 w20Var = aj3Var.f394832e.f412166e;
                    boolean z16 = w20Var != null ? w20Var.f413087g : true;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "update common used data refreshImmediately:%b", Boolean.valueOf(z16));
                    ((l0) h9.Ma(l0.class)).x0(aj3Var.f394832e.f412165d, 0L, z16, 3, null);
                    j0.a(aj3Var.f394832e.f412166e);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "onCgiBack, next_req_interval:%d, now:%d", Integer.valueOf(aj3Var.f394833f), Long.valueOf(jI1));
                if (aj3Var.f394833f >= 60) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COMMON_USE_NEXT_REQ_INTERVAL_LONG, Long.valueOf(aj3Var.f394833f));
                    j0.f72076o = aj3Var.f394833f;
                }
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_COMMON_USE_LAST_REQUEST_TIME_LONG, Long.valueOf(jI1));
            j0.f72075n = jI1;
        }
    }
}
