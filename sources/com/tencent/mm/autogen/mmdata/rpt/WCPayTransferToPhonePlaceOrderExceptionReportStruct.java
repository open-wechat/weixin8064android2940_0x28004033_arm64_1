package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WCPayTransferToPhonePlaceOrderExceptionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59190d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f59191e = "";

    @Override // ql3.a
    public int g() {
        return 18263;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59190d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59191e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f59190d);
        stringBuffer.append("\r\nReqKey:");
        stringBuffer.append(this.f59191e);
        return stringBuffer.toString();
    }
}
