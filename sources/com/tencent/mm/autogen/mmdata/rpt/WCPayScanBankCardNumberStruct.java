package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WCPayScanBankCardNumberStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59185d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59186e = 0;

    @Override // ql3.a
    public int g() {
        return 15509;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59185d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59186e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f59185d);
        stringBuffer.append("\r\nCostTime:");
        stringBuffer.append(this.f59186e);
        return stringBuffer.toString();
    }
}
