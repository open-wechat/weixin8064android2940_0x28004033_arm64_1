package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class VoipExceptionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58834d;

    /* renamed from: e, reason: collision with root package name */
    public long f58835e;

    @Override // ql3.a
    public int g() {
        return 27080;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f58834d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58835e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ds:0\r\nreasonCode:");
        stringBuffer.append(this.f58834d);
        stringBuffer.append("\r\nrecall:");
        stringBuffer.append(this.f58835e);
        return stringBuffer.toString();
    }
}
