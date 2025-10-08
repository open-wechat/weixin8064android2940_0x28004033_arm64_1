package com.tencent.mm.plugin.appbrand.appcache;

import com.google.android.gms.dynamite.ProviderConstants;

/* loaded from: classes4.dex */
public final class p5 extends gl.y8 {

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f71317t;

    static {
        String[] strArr = {"key", ProviderConstants.API_COLNAME_FEATURE_VERSION};
        f71317t = gl.y8.initAutoDBInfo(p5.class);
        String str = " PRIMARY KEY (";
        for (int i16 = 0; i16 < 2; i16++) {
            str = str + ", " + strArr[i16];
        }
        String str2 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71317t;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str2);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.y8, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71317t;
    }
}
