package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class AudioRouteReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52646d;

    /* renamed from: e, reason: collision with root package name */
    public int f52647e;

    /* renamed from: f, reason: collision with root package name */
    public int f52648f;

    /* renamed from: h, reason: collision with root package name */
    public int f52650h;

    /* renamed from: i, reason: collision with root package name */
    public long f52651i;

    /* renamed from: j, reason: collision with root package name */
    public int f52652j;

    /* renamed from: g, reason: collision with root package name */
    public String f52649g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52653k = "";

    @Override // ql3.a
    public int g() {
        return 28590;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52646d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52647e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52648f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52649g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52650h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52651i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52652j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52653k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReportType:");
        stringBuffer.append(this.f52646d);
        stringBuffer.append("\r\nUseCase:");
        stringBuffer.append(this.f52647e);
        stringBuffer.append("\r\nPortType:");
        stringBuffer.append(this.f52648f);
        stringBuffer.append("\r\nRouteTo:");
        stringBuffer.append(this.f52649g);
        stringBuffer.append("\r\nOpType:");
        stringBuffer.append(this.f52650h);
        stringBuffer.append("\r\nPrevDeviceTillTime:");
        stringBuffer.append(this.f52651i);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f52652j);
        stringBuffer.append("\r\nCurrentDevice:");
        stringBuffer.append(this.f52653k);
        return stringBuffer.toString();
    }
}
