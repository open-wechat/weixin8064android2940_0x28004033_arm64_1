package com.tencent.mm.plugin.appbrand.appcache;

import com.google.android.gms.dynamite.ProviderConstants;

/* loaded from: classes8.dex */
public final class w8 extends s {
    public static final String[] I;

    /* renamed from: J, reason: collision with root package name */
    public static final ht4.e0 f71628J;

    static {
        String[] strArr = {"appId", ProviderConstants.API_COLNAME_FEATURE_VERSION, "debugType"};
        I = strArr;
        f71628J = gl.j0.initAutoDBInfo(w8.class);
        String str = " PRIMARY KEY (";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71628J;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.j0, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71628J;
    }
}
