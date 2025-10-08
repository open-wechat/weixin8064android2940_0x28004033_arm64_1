package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ServiceAcctMuteOpStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57313d;

    /* renamed from: e, reason: collision with root package name */
    public long f57314e;

    /* renamed from: f, reason: collision with root package name */
    public long f57315f;

    @Override // ql3.a
    public int g() {
        return 25901;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57313d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57314e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57315f);
        stringBuffer.append(",0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f57313d);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f57314e);
        stringBuffer.append("\r\nServiceUnReadReddotNumber:");
        stringBuffer.append(this.f57315f);
        stringBuffer.append("\r\nServiceAcctCount:0\r\nEnableNumberNoticeAcctCount:0\r\nEnableNumberNoticeAcctCountFromSearch:0");
        return stringBuffer.toString();
    }
}
