package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class mobile_network_registerStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60229d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f60230e = "";

    @Override // ql3.a
    public int g() {
        return 19822;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f60229d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60230e);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:0\r\nRegisterMobile:");
        stringBuffer.append(this.f60229d);
        stringBuffer.append("\r\nDeviceID:");
        stringBuffer.append(this.f60230e);
        stringBuffer.append("\r\nAction:0\r\nResult:0");
        return stringBuffer.toString();
    }
}
