package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes4.dex */
public final class t5 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f71564e = {ht4.l0.getCreateSQLs(x5.f71656u, "PluginCodeUsageLRURecord")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f71565d;

    public t5(ht4.i0 i0Var) {
        super(i0Var, x5.f71656u, "PluginCodeUsageLRURecord", gl.a9.f248268i);
        this.f71565d = i0Var;
    }

    public void x0(String str, int i16) {
        x5 x5Var = new x5();
        x5Var.field_appId = str;
        x5Var.field_version = i16;
        super.delete(x5Var, x5.f71655t);
    }
}
