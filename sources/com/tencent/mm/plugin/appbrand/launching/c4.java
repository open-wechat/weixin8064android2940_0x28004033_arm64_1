package com.tencent.mm.plugin.appbrand.launching;

import wq4.l53;

/* loaded from: classes8.dex */
public final class c4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l53[] f79654a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q4 f79655b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x6 f79656c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f79658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f79659f;

    public c4(l53[] l53VarArr, q4 q4Var, x6 x6Var, int i16, f4 f4Var, String str) {
        this.f79654a = l53VarArr;
        this.f79655b = q4Var;
        this.f79656c = x6Var;
        this.f79657d = i16;
        this.f79658e = f4Var;
        this.f79659f = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.appbrand.appcache.x7 x7Var;
        l53[] l53VarArr = this.f79654a;
        kotlin.jvm.internal.o.g(l53VarArr, "<this>");
        boolean z16 = false;
        l53 l53Var = l53VarArr[0];
        String str = l53Var != null ? l53Var.f403751e : null;
        boolean z17 = str == null || str.length() == 0;
        oh5.f0 f0Var = oh5.f0.f319900a;
        q4 q4Var = this.f79655b;
        if (z17) {
            Integer numValueOf = l53Var != null ? Integer.valueOf(l53Var.f403750d) : null;
            if ((numValueOf != null && numValueOf.intValue() == -2000011) || (numValueOf != null && numValueOf.intValue() == -2000004)) {
                z16 = true;
            }
            if (z16) {
                ((j4) q4Var.f80194h).invoke(y5.f80530h, numValueOf.toString());
                return f0Var;
            }
            ((j4) q4Var.f80194h).invoke(y5.f80532m, "invalid url");
            return f0Var;
        }
        kotlin.jvm.internal.o.d(l53Var);
        StringBuilder sb6 = new StringBuilder("Downloader.fallbackLegacy with ");
        x6 x6Var = this.f79656c;
        sb6.append(x6Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", sb6.toString(), null);
        k11.b[] bVarArr = new k11.b[1];
        f4 f4Var = this.f79658e;
        b4 b4Var = new b4(q4Var, f4Var, l53Var, bVarArr);
        if (com.tencent.mm.plugin.appbrand.appcache.g0.a(x6Var.f80503g)) {
            String string = q4Var.f80196j.toString();
            int i16 = x6Var.f80503g;
            String str2 = x6Var.f80505i;
            String str3 = l53Var.f403751e;
            a4 a4Var = new a4(this.f79659f);
            if (com.tencent.mm.plugin.appbrand.appcache.da.fa() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgUpdater", "startDownloadDebugPkg with keyGen, get null updater instance!!!", null);
            } else {
                x7Var = new com.tencent.mm.plugin.appbrand.appcache.x7(string, i16, str2, str3, a4Var);
                if (!com.tencent.mm.plugin.appbrand.appcache.da.ya(x7Var, b4Var)) {
                }
                bVarArr[0] = x7Var;
            }
            x7Var = null;
            bVarArr[0] = x7Var;
        } else {
            bVarArr[0] = com.tencent.mm.plugin.appbrand.appcache.da.c(q4Var.f80196j.toString(), x6Var.f80503g, this.f79657d, l53Var.f403751e, q4Var.f80190d, b4Var);
        }
        k11.b bVar = bVarArr[0];
        if (bVar != null) {
            return Boolean.valueOf(q4Var.f80200n.add(bVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "Downloader.fallbackLegacy failed with " + x6Var, null);
        f4.b(f4Var, k11.c.ENV_ERR, null, l53Var);
        return f0Var;
    }
}
