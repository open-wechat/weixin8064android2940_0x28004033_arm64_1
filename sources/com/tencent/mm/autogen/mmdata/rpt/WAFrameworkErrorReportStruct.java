package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAFrameworkErrorReportStruct extends a {

    /* renamed from: h, reason: collision with root package name */
    public long f59019h;

    /* renamed from: j, reason: collision with root package name */
    public long f59021j;

    /* renamed from: d, reason: collision with root package name */
    public String f59015d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59016e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59017f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f59018g = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59020i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f59022k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59023l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f59024m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59025n = 0;

    @Override // ql3.a
    public int g() {
        return 31226;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59015d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59016e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59017f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59018g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59019h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59020i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59021j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59022k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59023l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59024m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59025n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59015d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59016e);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f59017f);
        stringBuffer.append("\r\nAppServiceType:");
        stringBuffer.append(this.f59018g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59019h);
        stringBuffer.append("\r\nSceneNote:");
        stringBuffer.append(this.f59020i);
        stringBuffer.append("\r\nWeAppVersion:");
        stringBuffer.append(this.f59021j);
        stringBuffer.append("\r\nPublibVersionStr:");
        stringBuffer.append(this.f59022k);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59023l);
        stringBuffer.append("\r\nErrorStack:");
        stringBuffer.append(this.f59024m);
        stringBuffer.append("\r\nErrorTimestamp:");
        stringBuffer.append(this.f59025n);
        return stringBuffer.toString();
    }
}
