package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsActivityPostActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57515d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57516e = "";

    @Override // ql3.a
    public int g() {
        return 31314;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57515d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57516e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f57515d);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f57516e);
        return stringBuffer.toString();
    }
}
