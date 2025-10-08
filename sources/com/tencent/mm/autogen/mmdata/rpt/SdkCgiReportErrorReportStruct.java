package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class SdkCgiReportErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57235d;

    /* renamed from: e, reason: collision with root package name */
    public String f57236e = "";

    @Override // ql3.a
    public int g() {
        return 30513;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57235d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57236e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ErrorType:");
        stringBuffer.append(this.f57235d);
        stringBuffer.append("\r\nErrorSource:");
        stringBuffer.append(this.f57236e);
        return stringBuffer.toString();
    }
}
