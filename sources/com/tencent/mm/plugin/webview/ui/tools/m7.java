package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes6.dex */
public class m7 {

    /* renamed from: i */
    public static final m7 f175628i = new m7();

    /* renamed from: a */
    public String f175629a;

    /* renamed from: b */
    public int f175630b;

    /* renamed from: c */
    public String f175631c;

    /* renamed from: d */
    public String f175632d;

    /* renamed from: e */
    public String f175633e;

    /* renamed from: f */
    public String f175634f;

    /* renamed from: g */
    public boolean f175635g = false;

    /* renamed from: h */
    public com.tencent.mm.plugin.webview.stub.v0 f175636h = null;

    public void a() {
        String str = this.f175629a;
        this.f175635g = true;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        c(4, "", 0);
        this.f175629a = null;
    }

    public String b() {
        return this.f175629a;
    }

    public final void c(int i16, String str, int i17) {
        tv0.x xVar = new tv0.x();
        xVar.a("20adInfo", this.f175629a + ",");
        xVar.a("21optype", i16 + ",");
        xVar.a("22sessionId", this.f175631c + ",");
        xVar.a("23currURL", this.f175634f + ",");
        xVar.a("24referURL", str + ",");
        xVar.a("25errCode", i17 + ",");
        xVar.a("26networkType", this.f175630b + ",");
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        sb6.append(",");
        xVar.a("27timeStamp", sb6.toString());
        xVar.a("28ssid", this.f175632d + ",");
        xVar.a("29bssid", this.f175633e + ",");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewReportUtil", "report logbuffer adPageOp(13791): optype:%d, sessionId:%s, currUrl:%s, referUrl:%s, errCode:%d, networkType:%d", Integer.valueOf(i16), this.f175631c, this.f175634f, str, Integer.valueOf(i17), Integer.valueOf(this.f175630b));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13791, xVar);
        if (this.f175636h == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewReportUtil", "report invoker null", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("ad_report_data_str", xVar.toString());
        try {
            this.f175636h.V3(1295, bundle);
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewReportUtil", "report: exp:%s", e16);
        }
    }

    public void d(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewReportUtil", "setting traceid " + str + ",usename " + str2, null);
        this.f175629a = str;
        this.f175630b = com.tencent.mm.plugin.webview.model.w5.e();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        sb6.append("");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        this.f175631c = com.tencent.mm.sdk.platformtools.z2.a(sb6.toString());
        this.f175632d = "";
        this.f175633e = "";
        this.f175635g = false;
    }
}
