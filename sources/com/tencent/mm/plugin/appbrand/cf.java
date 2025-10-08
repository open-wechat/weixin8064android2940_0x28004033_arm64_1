package com.tencent.mm.plugin.appbrand;

import java.util.HashMap;

/* loaded from: classes8.dex */
public abstract class cf {
    public static boolean a(k6 k6Var) {
        return k6Var.a0().C1 == 1;
    }

    public static void b(k6 k6Var, String str) {
        bf bfVar = new bf();
        HashMap map = new HashMap(1);
        map.put("currentPath", str);
        bfVar.t(map);
        bfVar.u((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p);
        bfVar.m();
    }
}
