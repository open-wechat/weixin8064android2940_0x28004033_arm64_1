package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class SnsChoosePostBussinessReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57552d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57553e;

    /* renamed from: f, reason: collision with root package name */
    public long f57554f;

    @Override // ql3.a
    public int g() {
        return 21182;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57552d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57553e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57554f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f57552d);
        stringBuffer.append("\r\nopType:");
        stringBuffer.append(this.f57553e);
        stringBuffer.append("\r\nclickType:");
        stringBuffer.append(this.f57554f);
        return stringBuffer.toString();
    }
}
