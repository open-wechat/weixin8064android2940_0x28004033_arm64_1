package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsErrorCommonReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57622d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57623e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57624f = "";

    @Override // ql3.a
    public int g() {
        return 23879;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57622d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57623e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f57624f);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Code:");
        stringBuffer.append(this.f57622d);
        stringBuffer.append("\r\nStringParam1:");
        stringBuffer.append(this.f57623e);
        stringBuffer.append("\r\nLongParam1:0\r\nIntParam1:0\r\nStringParam2:");
        stringBuffer.append(this.f57624f);
        stringBuffer.append("\r\nLongParam2:0\r\nIntParam2:0");
        return stringBuffer.toString();
    }
}
