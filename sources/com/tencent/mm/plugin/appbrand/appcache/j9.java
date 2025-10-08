package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import nt0.ac;

/* loaded from: classes6.dex */
public final class j9 implements ac {

    /* renamed from: d, reason: collision with root package name */
    public static final Map f71218d;

    static {
        HashMap map = new HashMap();
        map.put("AppBrandNotify", new g9(null));
        map.put("AppPublicLibraryNotify", new i9(null));
        map.put("mmbizwxaconfig", new e9(null));
        map.put("ForceOpenAppNotify", new com.tencent.mm.plugin.appbrand.debugger.c0());
        map.put("AppBrandForceKill", new com.tencent.mm.plugin.appbrand.debugger.b0());
        if (DebuggerShell.f73159d) {
            map.put("AppBrandTestUpdateWxaUsageListNotify", new com.tencent.mm.plugin.appbrand.debugger.u0());
        }
        f71218d = Collections.unmodifiableMap(map);
    }

    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        if (rg0.j1.a()) {
            String strG = yy0.j1.g(p0Var.f66635a.f395287h);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "msg content is null", null);
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new c9(this, strG), "MicroMsg.AppBrand.WxaPkgPushingXmlHandler");
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
