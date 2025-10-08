package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class AbnormalEmoticonClientReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52351d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f52352e;

    @Override // ql3.a
    public int g() {
        return 24826;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52351d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52352e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Md5:");
        stringBuffer.append(this.f52351d);
        stringBuffer.append("\r\nReason:");
        stringBuffer.append(this.f52352e);
        return stringBuffer.toString();
    }
}
