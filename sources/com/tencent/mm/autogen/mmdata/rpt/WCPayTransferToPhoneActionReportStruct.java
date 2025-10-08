package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WCPayTransferToPhoneActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59187d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final String f59188e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59189f = 0;

    @Override // ql3.a
    public int g() {
        return 18262;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59187d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59188e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59189f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f59187d);
        stringBuffer.append("\r\nReqKey:");
        stringBuffer.append(this.f59188e);
        stringBuffer.append("\r\nEnterSettingScene:");
        stringBuffer.append(this.f59189f);
        return stringBuffer.toString();
    }
}
