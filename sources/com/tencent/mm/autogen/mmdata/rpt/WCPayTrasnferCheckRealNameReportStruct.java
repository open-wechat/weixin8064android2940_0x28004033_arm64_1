package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WCPayTrasnferCheckRealNameReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59192d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f59193e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59194f = 0;

    @Override // ql3.a
    public int g() {
        return 16016;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59192d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59193e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59194f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReportScene:");
        stringBuffer.append(this.f59192d);
        stringBuffer.append("\r\nTransferUserName:");
        stringBuffer.append(this.f59193e);
        stringBuffer.append("\r\nTransferAmount:");
        stringBuffer.append(this.f59194f);
        return stringBuffer.toString();
    }

    public WCPayTrasnferCheckRealNameReportStruct p(String str) {
        this.f59193e = b("TransferUserName", str, true);
        return this;
    }
}
