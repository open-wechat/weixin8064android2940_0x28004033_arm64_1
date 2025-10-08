package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import rd5.t0;

/* loaded from: classes8.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f73265a = new n0();

    /* renamed from: b, reason: collision with root package name */
    public static int f73266b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f73267c;

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f73268d;

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f73269e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f73270f;

    static {
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        f73266b = r4VarA != null ? r4VarA.getInt("ConsolePrinterPrintLevel", Integer.MAX_VALUE) : Integer.MAX_VALUE;
        f73267c = oh5.h.a(l0.f73261d);
        f73268d = oh5.h.a(k0.f73255d);
        f73269e = oh5.h.a(m0.f73263d);
        f73270f = oh5.h.a(g0.f73248d);
    }

    public final void a() {
        m2.j("MicroMsg.AppBrand.ConsolePrinterAccessible", "enable", null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            int i16 = f73266b;
            if (2 <= i16 && i16 < 6) {
                if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(a3.f181960a)) {
                    if (c()) {
                        ((t0) t0.f344539d).B(j0.f73253d);
                    }
                    if (c() || ((Boolean) ((oh5.n) f73268d).getValue()).booleanValue()) {
                        g gVarB = b();
                        gVarB.f73243b = f73266b;
                        fk.q0.f230070k = gVarB;
                        return;
                    }
                    return;
                }
                if (c()) {
                    h70.i iVar = (h70.i) bv4.n0.c(h70.i.class);
                    Context context = a3.f181960a;
                    i0 i0Var = new i0();
                    String strA = po4.a.a();
                    ((g70.f) iVar).getClass();
                    RequestFloatWindowPermissionDialog.J6(context, "\u4f60\u7684\u624b\u673a\u6ca1\u6709\u6388\u6743\u5fae\u4fe1\u83b7\u5f97\u6d6e\u7a97\u6743\u9650\uff0c\u65e0\u6cd5\u6253\u5f00console\u8f93\u51fa\u9762\u677f", new pp4.f0(i0Var), true, strA);
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.AppBrand.ConsolePrinterAccessible", "enable, not need", null);
    }

    public final g b() {
        return (g) ((oh5.n) f73270f).getValue();
    }

    public final boolean c() {
        return ((Boolean) ((oh5.n) f73267c).getValue()).booleanValue();
    }
}
