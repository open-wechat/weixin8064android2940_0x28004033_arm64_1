package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import bv4.n0;
import d63.n;
import java.util.HashMap;
import java.util.Map;
import x61.z;

/* loaded from: classes8.dex */
public final class a extends z {
    @Override // x61.z
    public Map D() {
        HashMap map = new HashMap();
        int iFa = ((n) ((c63.f) n0.c(c63.f.class))).fa();
        map.put("isFreeSimCard", Boolean.valueOf(iFa == 3 || iFa == 4 || iFa == 5));
        return map;
    }
}
