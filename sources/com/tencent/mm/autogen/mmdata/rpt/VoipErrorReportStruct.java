package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f58832d;

    /* renamed from: e, reason: collision with root package name */
    public String f58833e = "";

    @Override // ql3.a
    public int g() {
        return 26424;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58832d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58833e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("errorCode:");
        stringBuffer.append(this.f58832d);
        stringBuffer.append("\r\nerrorInfo:");
        stringBuffer.append(this.f58833e);
        return stringBuffer.toString();
    }
}
