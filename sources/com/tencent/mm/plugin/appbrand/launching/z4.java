package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes4.dex */
public final class z4 extends gl.i2 {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f80566r;

    /* renamed from: s, reason: collision with root package name */
    public static final ht4.e0 f80567s = gl.i2.initAutoDBInfo(z4.class);

    static {
        String[] strArr = {"appId", "versionType"};
        f80566r = strArr;
        String str = " PRIMARY KEY (";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f80567s;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.i2, ht4.f0
    public ht4.e0 getDBInfo() {
        return f80567s;
    }
}
