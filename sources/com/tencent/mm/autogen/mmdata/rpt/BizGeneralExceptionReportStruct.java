package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class BizGeneralExceptionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52698d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f52699e = "";

    @Override // ql3.a
    public int g() {
        return 35254;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52698d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52699e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:");
        stringBuffer.append(this.f52698d);
        stringBuffer.append("\r\ndata:");
        stringBuffer.append(this.f52699e);
        return stringBuffer.toString();
    }
}
