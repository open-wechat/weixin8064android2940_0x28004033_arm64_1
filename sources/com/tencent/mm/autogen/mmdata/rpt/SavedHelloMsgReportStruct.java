package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class SavedHelloMsgReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57233d;

    /* renamed from: e, reason: collision with root package name */
    public long f57234e;

    @Override // ql3.a
    public int g() {
        return 28239;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57233d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57234e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f57233d);
        stringBuffer.append("\r\ncontentStatus:");
        stringBuffer.append(this.f57234e);
        return stringBuffer.toString();
    }
}
