package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes4.dex */
public final class a5 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f79612d = {ht4.l0.getCreateSQLs(z4.f80567s, "DevPkgLaunchExtInfo")};

    public a5(ht4.i0 i0Var) {
        super(i0Var, z4.f80567s, "DevPkgLaunchExtInfo", gl.i2.f250009h);
    }

    public boolean G0(String str, int i16, String str2) {
        return O0(str, i16, str2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0096 -> B:56:0x00a3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean O0(java.lang.String r11, int r12, java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.a5.O0(java.lang.String, int, java.lang.String, boolean):boolean");
    }

    public String x0(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        z4 z4Var = new z4();
        z4Var.field_appId = str;
        z4Var.field_versionType = i16;
        return super.get(z4Var, z4.f80566r) ? z4Var.field_extJson : "";
    }
}
