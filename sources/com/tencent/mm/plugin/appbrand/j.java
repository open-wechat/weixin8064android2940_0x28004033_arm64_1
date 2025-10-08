package com.tencent.mm.plugin.appbrand;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class j extends LinkedHashMap {
    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        boolean z16 = size() > (com.tencent.mm.plugin.appbrand.ui.s7.h() ? 5 : 3);
        if (z16) {
            k6 k6Var = (k6) entry.getValue();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBridge", "%s will be removed from sKeepNoRecycleRuntimeMap", k6Var.toString());
            ((rd5.t0) rd5.t0.f344539d).B(new i(this, k6Var));
        }
        return z16;
    }
}
