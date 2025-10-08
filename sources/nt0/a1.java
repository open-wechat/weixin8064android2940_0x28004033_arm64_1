package nt0;

import android.net.Uri;

/* loaded from: classes7.dex */
public final class a1 implements vj.w6 {

    /* renamed from: f */
    public static com.tencent.mm.sdk.platformtools.r4 f314080f;

    /* renamed from: g */
    public static boolean f314081g;

    /* renamed from: h */
    public static int f314082h;

    /* renamed from: i */
    public static boolean f314083i;

    /* renamed from: d */
    public static final a1 f314078d = new a1();

    /* renamed from: e */
    public static final oh5.g f314079e = oh5.h.a(z0.f314559d);

    /* renamed from: m */
    public static final l44.g0 f314084m = y0.f314549d;

    @Override // vj.w6
    public boolean J() {
        if (!f314083i) {
            a();
        }
        return f314081g && f314082h == 2;
    }

    @Override // vj.w6
    public void W0(int i16, String str) {
        if (str != null && f314081g) {
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            r3(i16, str, x1.c(str));
        }
    }

    @Override // vj.w6
    public boolean Y5(String url, String host) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(host, "host");
        if (!f314083i) {
            a();
        }
        Uri uri = Uri.parse(url);
        return f314081g && uri != null && uri.getHost() != null && wk5.i0.o(uri.getHost(), host, false, 2, null);
    }

    public void a() {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizTeenModeService", "initBizTeenModeService account not ready", null);
            return;
        }
        if (((l44.a0) bv4.n0.c(l44.a0.class)) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizTeenModeService", "initBizTeenModeService service null and ignore", null);
            return;
        }
        ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(f314084m);
        f314081g = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        f314082h = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
        int i16 = rg0.m.i();
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizTeenModeService", "initBizTeenModeService invalid account", null);
            f314080f = null;
            return;
        }
        String str = i16 + "_biz_teen_mode_mmkv";
        com.tencent.mm.sdk.platformtools.r4 r4VarI = com.tencent.mm.sdk.platformtools.r4.I(str, 2, null);
        f314080f = r4VarI;
        if (r4VarI != null) {
            r4VarI.putBoolean("is_teen_mode", f314081g);
        }
        com.tencent.mm.sdk.platformtools.r4 r4Var = f314080f;
        if (r4Var != null) {
            r4Var.putInt("biz_teen_mode_acct_option", f314082h);
        }
        f314083i = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTeenModeService", "initBizTeenModeService key: %s, isTeenMode: %b, bizAcctOption: %d", str, Boolean.valueOf(f314081g), Integer.valueOf(f314082h));
    }

    @Override // vj.w6
    public String c9() {
        return (String) ((oh5.n) f314079e).getValue();
    }

    @Override // vj.w6
    public boolean i9() {
        if (!f314083i) {
            a();
        }
        return !f314081g || f314082h == 1;
    }

    @Override // vj.w6
    public boolean isTeenMode() {
        if (!f314083i) {
            a();
        }
        return f314081g;
    }

    @Override // vj.w6
    public void p6(gl.f1 f1Var) {
        if (f1Var != null && f314081g) {
            String str = f1Var.field_username;
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20911, 1, str, x1.c(str));
        }
    }

    @Override // vj.w6
    public void r3(int i16, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20912, 1, Integer.valueOf(i16), str, str2);
    }
}
