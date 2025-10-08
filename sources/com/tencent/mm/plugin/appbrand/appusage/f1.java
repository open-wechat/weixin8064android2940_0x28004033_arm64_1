package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes4.dex */
public final class f1 extends gl.a0 {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f72021r;

    /* renamed from: s, reason: collision with root package name */
    public static final ht4.e0 f72022s;

    static {
        String[] strArr = {gl.d4.COL_USERNAME, "versionType"};
        f72021r = strArr;
        f72022s = gl.a0.initAutoDBInfo(f1.class);
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f72022s;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.a0, ht4.f0
    public ht4.e0 getDBInfo() {
        return null;
    }
}
