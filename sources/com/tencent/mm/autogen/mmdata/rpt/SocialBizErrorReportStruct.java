package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SocialBizErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57889d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f57890e = -1;

    /* renamed from: f, reason: collision with root package name */
    public String f57891f = "";

    @Override // ql3.a
    public int g() {
        return 31506;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57889d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57890e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57891f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f57889d);
        stringBuffer.append("\r\nErrorType:");
        stringBuffer.append(this.f57890e);
        stringBuffer.append("\r\nErrorMsg:");
        stringBuffer.append(this.f57891f);
        return stringBuffer.toString();
    }
}
