package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes6.dex */
public final class t2 extends gl.g0 {

    /* renamed from: v, reason: collision with root package name */
    public static final String[] f72161v;

    /* renamed from: w, reason: collision with root package name */
    public static final ht4.e0 f72162w;

    static {
        String[] strArr = {gl.d4.COL_USERNAME, "versionType"};
        f72161v = strArr;
        f72162w = gl.g0.initAutoDBInfo(t2.class);
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f72162w;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.g0, ht4.f0
    public ht4.e0 getDBInfo() {
        return f72162w;
    }
}
