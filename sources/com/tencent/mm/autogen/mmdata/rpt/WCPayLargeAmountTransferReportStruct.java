package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WCPayLargeAmountTransferReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59177d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59178e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f59179f = "";

    @Override // ql3.a
    public int g() {
        return 17072;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59177d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59178e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59179f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f59177d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f59178e);
        stringBuffer.append("\r\nOrderId:");
        stringBuffer.append(this.f59179f);
        return stringBuffer.toString();
    }
}
