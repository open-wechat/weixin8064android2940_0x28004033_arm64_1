package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public class v5 {

    /* renamed from: a */
    public long f173084a;

    /* renamed from: b */
    public String f173085b;

    /* renamed from: c */
    public boolean f173086c = true;

    /* renamed from: d */
    public int f173087d;

    /* renamed from: e */
    public String f173088e;

    public v5(w5 w5Var) {
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewReporter", "WebviewPreGetDNSReporter, netType = %d, costTime = %d, url = %s, isSuccess = %s", Integer.valueOf(w5.e()), Long.valueOf(this.f173084a), this.f173085b, Boolean.valueOf(this.f173086c));
        String str = this.f173088e;
        Object[] objArr = new Object[11];
        objArr[0] = 1;
        objArr[1] = Long.valueOf(this.f173084a);
        objArr[2] = Integer.valueOf(com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a));
        String strReplace = this.f173085b;
        if (strReplace != null) {
            strReplace = strReplace.replace(",", "!");
        }
        objArr[3] = strReplace;
        objArr[4] = 0;
        objArr[5] = 0;
        objArr[6] = 0;
        objArr[7] = Integer.valueOf(w5.f173104p);
        objArr[8] = Integer.valueOf(w5.f173105q);
        objArr[9] = Integer.valueOf(this.f173087d);
        objArr[10] = this.f173088e;
        w5.a(str, objArr);
        if (!this.f173086c) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(32L, 12L, 1L, true);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(32L, 1L, 1L, true);
        g0Var.idkeyStat(32L, 5L, this.f173084a, true);
    }
}
