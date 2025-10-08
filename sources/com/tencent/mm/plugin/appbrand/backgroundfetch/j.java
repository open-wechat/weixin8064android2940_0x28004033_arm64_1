package com.tencent.mm.plugin.appbrand.backgroundfetch;

import gl.d4;

/* loaded from: classes4.dex */
public class j extends gl.s {

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f72424z;

    static {
        String[] strArr = {d4.COL_USERNAME, "fetchType"};
        f72424z = gl.s.initAutoDBInfo(j.class);
        String str = " PRIMARY KEY ( ";
        for (int i16 = 0; i16 < 2; i16++) {
            str = str + ", " + strArr[i16];
        }
        String str2 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f72424z;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str2);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.s, ht4.f0
    public ht4.e0 getDBInfo() {
        return f72424z;
    }
}
