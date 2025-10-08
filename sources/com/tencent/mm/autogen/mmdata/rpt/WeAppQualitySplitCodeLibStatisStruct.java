package com.tencent.mm.autogen.mmdata.rpt;

import fl.f0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySplitCodeLibStatisStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public f0 f59808f;

    /* renamed from: d, reason: collision with root package name */
    public String f59806d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f59807e = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59809g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f59810h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f59811i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59812j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f59813k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59814l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f59815m = 0;

    @Override // ql3.a
    public int g() {
        return 17120;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59806d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59807e);
        stringBuffer.append(",");
        f0 f0Var = this.f59808f;
        stringBuffer.append(f0Var != null ? f0Var.f230813d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59809g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59810h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59811i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59812j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59813k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59814l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59815m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f59806d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59807e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59808f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59809g);
        stringBuffer.append("\r\nProvider:");
        stringBuffer.append(this.f59810h);
        stringBuffer.append("\r\nVersion:");
        stringBuffer.append(this.f59811i);
        stringBuffer.append("\r\nStage:");
        stringBuffer.append(this.f59812j);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59813k);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f59814l);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59815m);
        return stringBuffer.toString();
    }
}
