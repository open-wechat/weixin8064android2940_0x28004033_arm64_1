package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public final class r5 extends gl.z8 {

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f71539t;

    /* renamed from: u, reason: collision with root package name */
    public static final ht4.e0 f71540u = gl.z8.initAutoDBInfo(r5.class);

    static {
        String[] strArr = {"appId", "type"};
        f71539t = strArr;
        String str = " PRIMARY KEY (";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71540u;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.z8, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71540u;
    }
}
