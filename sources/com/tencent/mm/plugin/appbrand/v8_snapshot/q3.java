package com.tencent.mm.plugin.appbrand.v8_snapshot;

import gl.nc;

/* loaded from: classes8.dex */
public final class q3 extends nc {
    public static final String[] Q;
    public static final ht4.e0 R = nc.initAutoDBInfo(q3.class);

    static {
        String[] strArr = {"arch", "wxaPkgPath", "snapshotCategory"};
        Q = strArr;
        StringBuilder sb6 = new StringBuilder("PRIMARY KEY ( ");
        int i16 = 0;
        int i17 = 0;
        while (i16 < 3) {
            String str = strArr[i16];
            int i18 = i17 + 1;
            if (i17 != 0) {
                sb6.append(", ");
            }
            sb6.append(str);
            i16++;
            i17 = i18;
        }
        sb6.append(" )");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        R.f264829e += ", " + string;
    }
}
