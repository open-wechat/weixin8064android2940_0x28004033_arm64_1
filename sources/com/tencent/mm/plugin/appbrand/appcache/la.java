package com.tencent.mm.plugin.appbrand.appcache;

import gl.oc;

/* loaded from: classes4.dex */
public class la extends oc implements gc1.d {

    /* renamed from: r */
    public static final String[] f71259r;

    /* renamed from: s */
    public static final ht4.e0 f71260s = oc.initAutoDBInfo(la.class);

    /* renamed from: t */
    public static final String[] f71261t;

    static {
        String[] strArr = {"pluginAppID", "pluginAppVersion"};
        f71259r = strArr;
        String str = " PRIMARY KEY (";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71260s;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
        f71261t = new String[]{ht4.l0.getCreateSQLs(e0Var, "WxaPluginCodeVersionInfo")};
    }

    @Override // gl.oc, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71260s;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f71259r;
    }
}
