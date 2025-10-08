package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes4.dex */
public class j9 extends gl.hc implements gc1.d {

    /* renamed from: v */
    public static final ht4.e0 f79834v = gl.hc.initAutoDBInfo(gl.hc.class);

    /* renamed from: w */
    public static final String[] f79835w;

    /* renamed from: x */
    public static final String[] f79836x;

    static {
        String[] strArr = {"appId", "appType", "versionType"};
        f79835w = strArr;
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f79834v;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
        f79836x = new String[]{ht4.l0.getCreateSQLs(e0Var, "WxaAppidABTestInfo")};
    }

    @Override // gl.hc, ht4.f0
    public ht4.e0 getDBInfo() {
        return f79834v;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f79835w;
    }
}
