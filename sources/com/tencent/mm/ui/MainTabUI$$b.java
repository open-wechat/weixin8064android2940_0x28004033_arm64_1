package com.tencent.mm.ui;

import java.util.HashMap;
import java.util.Map;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final /* synthetic */ class MainTabUI$$b implements oq1.b {
    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        HashMap map2 = MainTabUI.f185347p;
        if (ym5.l.c(str, "page_in") && ((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).Na()) {
            HashMap map3 = new HashMap();
            if (!((pa0.k2) ((vj.p8) bv4.n0.c(vj.p8.class))).ga()) {
                String[] strArr = {"Listen.Entrance", "Listen.MentionEntrance"};
                for (int i16 = 0; i16 < 2; i16++) {
                    String str2 = strArr[i16];
                    com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0(str2);
                    if (raVarI0 != null) {
                        kr2 kr2VarP0 = raVarI0.P0(str2);
                        vj.f9 f9Var = (vj.f9) bv4.n0.c(vj.f9.class);
                        lk2 ctrInfo = raVarI0.field_ctrInfo;
                        ((pa0.a4) f9Var).getClass();
                        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
                        map3.put("tyt_red_".concat(str2), w84.c.a(ctrInfo, kr2VarP0, "tyt_discover_enter"));
                    }
                }
            }
            ((pa0.k2) ((vj.p8) bv4.n0.c(vj.p8.class))).da(map3);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("tyt_discover_enter", "view_exp", map3, 31087);
        }
    }
}
