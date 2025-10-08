package com.tencent.mm.plugin.appbrand;

import com.tencent.magicbrush.MagicBrush;

/* loaded from: classes8.dex */
public class v6 implements w91.e {

    /* renamed from: a */
    public final /* synthetic */ u6 f85396a;

    public v6(u6 u6Var) {
        this.f85396a = u6Var;
    }

    public final MagicBrush a() {
        hd.p pVar;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f85396a.f84054b.f70473p;
        if (c0Var == null || (pVar = (hd.p) c0Var.H0(hd.p.class)) == null) {
            return null;
        }
        return ((hd.a) pVar).y();
    }

    public void b(String str, String str2) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f85396a.f84054b.f70473p;
        if (c0Var != null) {
            c0Var.e(str, str2, 0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandRuntimeWC", "MagicAdMiniProgramInstaller[%s], service is null, eventName: %s, message: %s", this.f85396a.f84054b.f70470m, str, str2);
        }
    }

    public void c() {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) this.f85396a.f84054b.f70473p;
        int i16 = (c0Var == null || c0Var.l0() == null || !c0Var.l0().R) ? 0 : 1;
        MagicBrush magicBrushA = a();
        if (i16 != 0 && magicBrushA != null) {
            magicBrushA.f();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "MagicAdMiniProgramInstaller[%s], onShowMBAD, isInFg: %d, mb: %s", this.f85396a.f84054b.f70470m, Integer.valueOf(i16), magicBrushA);
    }
}
