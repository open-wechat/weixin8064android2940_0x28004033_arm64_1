package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public class a6 extends gl.j9 implements gc1.d {

    /* renamed from: v, reason: collision with root package name */
    public static final String[] f71057v;

    /* renamed from: w, reason: collision with root package name */
    public static final ht4.e0 f71058w = gl.j9.initAutoDBInfo(a6.class);

    static {
        String[] strArr = {"appId", "appVersion"};
        f71057v = strArr;
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71058w;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.j9, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71058w;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f71057v;
    }
}
