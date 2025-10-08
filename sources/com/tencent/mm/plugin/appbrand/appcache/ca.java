package com.tencent.mm.plugin.appbrand.appcache;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public abstract class ca {
    public static final String a(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        int[] iArr = na5.a.f309581d;
        ArrayList arrayList = new ArrayList(3);
        for (int i17 = 0; i17 < 3; i17++) {
            arrayList.add("appId='" + new m5(appId, "", iArr[i17]) + '\'');
        }
        return "(" + ph5.n0.e0(arrayList, " or ", null, null, 0, null, null, 62, null) + ") and debugType=" + i16;
    }

    public static final String b(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        int[] iArr = na5.a.f309581d;
        ArrayList arrayList = new ArrayList(3);
        for (int i17 = 0; i17 < 3; i17++) {
            arrayList.add("appId!='" + new m5(appId, "", iArr[i17]) + '\'');
        }
        return wk5.b0.b("\n            appId like '" + appId + "$%' and " + ph5.n0.e0(arrayList, " and ", null, null, 0, null, null, 62, null) + " and debugType=" + i16 + "\n        ");
    }
}
