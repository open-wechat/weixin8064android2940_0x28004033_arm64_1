package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class MaasTipActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f56150d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f56151e = "";

    @Override // ql3.a
    public int g() {
        return 31129;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56150d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56151e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f56150d);
        stringBuffer.append("\r\nsessionid_:");
        stringBuffer.append(this.f56151e);
        return stringBuffer.toString();
    }
}
