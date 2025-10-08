package hb1;

import gl.gc;
import ht4.e0;
import ht4.l0;

/* loaded from: classes4.dex */
public class b extends gc implements gc1.d {
    public static final e0 A = gc.initAutoDBInfo(b.class);
    public static final String[] B;

    /* renamed from: z */
    public static final String[] f260419z;

    static {
        String[] strArr = {"appId", "commLibVersionId", "appVersionId", "pageURL"};
        f260419z = strArr;
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        e0 e0Var = A;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
        B = new String[]{l0.getCreateSQLs(e0Var, "WxaAppWebRenderingCacheAccessStatsTable")};
    }

    @Override // gl.gc, ht4.f0
    public e0 getDBInfo() {
        return A;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f260419z;
    }
}
