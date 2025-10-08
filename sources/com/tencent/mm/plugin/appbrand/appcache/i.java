package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public class i extends gl.f0 implements gc1.d {

    /* renamed from: r */
    public static final String[] f71190r;

    /* renamed from: s */
    public static final String[] f71191s;

    /* renamed from: t */
    public static final ht4.e0 f71192t = gl.f0.initAutoDBInfo(i.class);

    static {
        String[] strArr = {"appId", "appVersion"};
        f71190r = strArr;
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71192t;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
        f71191s = new String[]{ht4.l0.getCreateSQLs(e0Var, "AppBrandSeparatedPluginsCompatMarkTable")};
    }

    @Override // gl.f0, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71192t;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f71190r;
    }
}
