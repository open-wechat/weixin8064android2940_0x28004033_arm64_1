package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MultiDeleteContactsReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56390d;

    /* renamed from: e, reason: collision with root package name */
    public String f56391e = "";

    @Override // ql3.a
    public int g() {
        return 24832;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56390d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56391e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f56390d);
        stringBuffer.append("\r\nactionInfo:");
        stringBuffer.append(this.f56391e);
        return stringBuffer.toString();
    }
}
