package com.tencent.mm.plugin.appbrand.launching;

import wq4.l53;

/* loaded from: classes8.dex */
public final class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x6 f79697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l53[] f79698e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f4 f79699f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q4 f79700g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f79701h;

    public e4(x6 x6Var, l53[] l53VarArr, f4 f4Var, q4 q4Var, String str) {
        this.f79697d = x6Var;
        this.f79698e = l53VarArr;
        this.f79699f = f4Var;
        this.f79700g = q4Var;
        this.f79701h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue;
        x6 x6Var = this.f79697d;
        if (com.tencent.mm.plugin.appbrand.appcache.g0.b(x6Var.f80503g) && x6Var.f80508o) {
            Integer numA = w6.a(this.f79698e);
            if (numA == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.CommonPkgFetcher", "Downloader.start, get invalid app_version using needLatestVersion, request=" + x6Var, null);
                ((j4) this.f79700g.f80194h).invoke(y5.f80527e, "invalid cgi response");
                return;
            }
            iIntValue = numA.intValue();
        } else {
            iIntValue = x6Var.f80504h;
        }
        k11.c[] cVarArr = {k11.c.OK, k11.c.ENV_ERR, k11.c.DISK_FULL};
        int i16 = iIntValue;
        ((e65.q) e65.u.d()).u(new x3(this.f79698e, this.f79697d, this.f79700g, i16, this.f79699f, cVarArr)).u(new z3(this.f79698e, this.f79697d, this.f79700g, i16, this.f79699f, cVarArr)).u(new c4(this.f79698e, this.f79700g, this.f79697d, i16, this.f79699f, this.f79701h)).b(d4.f79674a);
    }
}
