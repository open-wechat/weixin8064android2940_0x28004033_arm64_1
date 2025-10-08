package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class CameraKitMethodReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52830d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f52831e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final int f52832f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final String f52833g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52834h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52835i = "";

    @Override // ql3.a
    public int g() {
        return 27195;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52830d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52831e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52832f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52833g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52834h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52835i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("MethodName:");
        stringBuffer.append(this.f52830d);
        stringBuffer.append("\r\nCostMs:");
        stringBuffer.append(this.f52831e);
        stringBuffer.append("\r\nErrorCode:");
        stringBuffer.append(this.f52832f);
        stringBuffer.append("\r\nErrorMsg:");
        stringBuffer.append(this.f52833g);
        stringBuffer.append("\r\nCpuInfo:");
        stringBuffer.append(this.f52834h);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52835i);
        return stringBuffer.toString();
    }
}
