package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes4.dex */
public class ta extends gl.b9 {

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f80328r;

    /* renamed from: s, reason: collision with root package name */
    public static final ht4.e0 f80329s = gl.b9.initAutoDBInfo(ta.class);

    static {
        String[] strArr = {"appId", "versionDesc"};
        f80328r = strArr;
        String str = " PRIMARY KEY (";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f80329s;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.b9, ht4.f0
    public ht4.e0 getDBInfo() {
        return null;
    }
}
