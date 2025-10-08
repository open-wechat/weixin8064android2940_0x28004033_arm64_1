package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes6.dex */
public final class MaasAIDialogActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f56104d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f56105e = "";

    @Override // ql3.a
    public int g() {
        return 31173;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56104d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56105e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f56104d);
        stringBuffer.append("\r\nsessionid_:");
        stringBuffer.append(this.f56105e);
        return stringBuffer.toString();
    }
}
