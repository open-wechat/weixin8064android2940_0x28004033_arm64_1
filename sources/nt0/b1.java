package nt0;

/* loaded from: classes7.dex */
public final class b1 implements vj.w6 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.r4 f314093d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f314094e;

    @Override // vj.w6
    public boolean J() {
        a();
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f314093d;
        boolean z16 = r4Var != null ? r4Var.getBoolean("is_teen_mode", false) : false;
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = this.f314093d;
        int i16 = r4Var2 != null ? r4Var2.getInt("biz_teen_mode_acct_option", -1) : -1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTeenModeServiceProxy", "isBizTeenModeDenyAll isTeenMode: %b, bizTeenModeAcctOption: %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        return z16 && i16 == 2;
    }

    @Override // vj.w6
    public void W0(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTeenModeServiceProxy", "reportTeenModeToast not implemented in non-MM process", null);
    }

    @Override // vj.w6
    public boolean Y5(String url, String host) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(host, "host");
        return a1.f314078d.Y5(url, host);
    }

    public final void a() {
        if (this.f314094e) {
            return;
        }
        String str = rg0.m.i() + "_biz_teen_mode_mmkv";
        this.f314093d = com.tencent.mm.sdk.platformtools.r4.I(str, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTeenModeServiceProxy", "initBizTeenModeServiceProxy key: %s", str);
        this.f314094e = true;
    }

    @Override // vj.w6
    public String c9() {
        return a1.f314078d.c9();
    }

    @Override // vj.w6
    public boolean i9() {
        a();
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f314093d;
        boolean z16 = r4Var != null ? r4Var.getBoolean("is_teen_mode", false) : false;
        if (!z16) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.r4 r4Var2 = this.f314093d;
        int i16 = r4Var2 != null ? r4Var2.getInt("biz_teen_mode_acct_option", -1) : -1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTeenModeServiceProxy", "isBizTeenModeAllowAll isTeenMode: %b, bizTeenModeAcctOption: %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        return !z16 || i16 == 1;
    }

    @Override // vj.w6
    public boolean isTeenMode() {
        a();
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f314093d;
        if (r4Var != null) {
            return r4Var.getBoolean("is_teen_mode", false);
        }
        return false;
    }

    @Override // vj.w6
    public void p6(gl.f1 f1Var) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTeenModeServiceProxy", "reportRemoveBizContact not implemented in non-MM process", null);
    }

    @Override // vj.w6
    public void r3(int i16, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTeenModeServiceProxy", "reportTeenModeToast not implemented in non-MM process", null);
    }
}
