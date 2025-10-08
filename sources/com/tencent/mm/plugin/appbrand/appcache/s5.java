package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public final class s5 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f71550e = {ht4.l0.getCreateSQLs(r5.f71540u, "PkgUsageLRURecord")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f71551d;

    public s5(ht4.i0 i0Var) {
        super(i0Var, r5.f71540u, "PkgUsageLRURecord", gl.z8.f254022i);
        this.f71551d = i0Var;
    }

    public void x0(String str, int i16) {
        r5 r5Var = new r5();
        r5Var.field_appId = str;
        r5Var.field_type = i16;
        super.delete(r5Var, r5.f71539t);
    }
}
