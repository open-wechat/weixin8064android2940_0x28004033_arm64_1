package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WCPaySaftyClickReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59182d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59183e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59184f = 0;

    @Override // ql3.a
    public int g() {
        return 15661;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59182d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59183e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59184f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickScene:");
        stringBuffer.append(this.f59182d);
        stringBuffer.append("\r\nReportValue:");
        stringBuffer.append(this.f59183e);
        stringBuffer.append("\r\nEntryScene:");
        stringBuffer.append(this.f59184f);
        return stringBuffer.toString();
    }
}
