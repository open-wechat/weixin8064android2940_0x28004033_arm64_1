package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public class z5 extends gc1.e {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f71689f = {ht4.l0.getCreateSQLs(y5.f71672w, "PredownloadEncryptPkgInfo")};

    /* renamed from: e, reason: collision with root package name */
    public final ht4.i0 f71690e;

    public z5(ht4.i0 i0Var) {
        super(i0Var, y5.f71672w, "PredownloadEncryptPkgInfo", gl.g9.f249704m);
        this.f71690e = i0Var;
    }

    public static boolean x0(y5 y5Var) throws Throwable {
        if (com.tencent.mm.sdk.platformtools.x8.K0(y5Var.field_pkgPath)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PredownloadEncryptPkgStorage", "checkPkgIntegrity, with %s path nil", y5Var.y0());
            return false;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(y5Var.field_pkgMd5)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PredownloadEncryptPkgStorage", "checkPkgIntegrity, with %s record md5 nil", y5Var.y0());
            return false;
        }
        String strQ = com.tencent.mm.vfs.w6.q(y5Var.field_pkgPath);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PredownloadEncryptPkgStorage", "checkPkgIntegrity with %s, file_md5(%s), record_md5(%s)", y5Var.y0(), strQ, y5Var.field_pkgMd5);
        return y5Var.field_pkgMd5.equals(strQ);
    }

    public y5 G0(String str, int i16, int i17) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        y5 y5Var = new y5();
        y5Var.field_appId = str;
        y5Var.field_type = i16;
        y5Var.field_version = i17;
        if (get(y5Var, y5.f71671v)) {
            return y5Var;
        }
        return null;
    }

    public y5 O0(String str, int i16, int i17) {
        y5 y5VarG0 = G0(str, i16, i17);
        if (y5VarG0 == null || !x0(y5VarG0)) {
            return null;
        }
        return y5VarG0;
    }
}
