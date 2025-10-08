package nt0;

/* loaded from: classes7.dex */
public final class y0 implements l44.g0 {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f314549d = new y0();

    @Override // l44.g0
    public final void onDataChanged() {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        int iD3 = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
        boolean z16 = (zIsTeenMode == a1.f314081g && iD3 == a1.f314082h) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTeenModeService", "onTeenModeDataChanged isTeenMode: %b, bizAcctOption: %d, isChanged: %b", Boolean.valueOf(zIsTeenMode), Integer.valueOf(iD3), Boolean.valueOf(z16));
        if (z16) {
            a1.f314081g = zIsTeenMode;
            a1.f314082h = iD3;
            a1 a1Var = a1.f314078d;
            com.tencent.mm.sdk.platformtools.r4 r4Var = a1.f314080f;
            if (r4Var != null) {
                r4Var.putBoolean("is_teen_mode", a1.f314081g);
            }
            com.tencent.mm.sdk.platformtools.r4 r4Var2 = a1.f314080f;
            if (r4Var2 != null) {
                r4Var2.putInt("biz_teen_mode_acct_option", a1.f314082h);
            }
            if (((sj1.u) rg0.j1.s(sj1.u.class)) != null) {
                com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.f89033i.getClass();
                com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.f89028d.a();
            }
        }
    }
}
