package com.tencent.mm.plugin.appbrand.appcache;

import com.google.android.gms.dynamite.ProviderConstants;

/* loaded from: classes4.dex */
public class x5 extends gl.a9 {

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f71655t;

    /* renamed from: u, reason: collision with root package name */
    public static final ht4.e0 f71656u;

    static {
        String[] strArr = {"appId", ProviderConstants.API_COLNAME_FEATURE_VERSION};
        f71655t = strArr;
        f71656u = gl.a9.initAutoDBInfo(x5.class);
        String str = " PRIMARY KEY (";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71656u;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.a9, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71656u;
    }
}
