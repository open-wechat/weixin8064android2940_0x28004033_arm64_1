package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class RtEnterSessionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57194d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57195e = "";

    @Override // ql3.a
    public int g() {
        return 20491;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57194d);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f57195e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Sessionid:");
        stringBuffer.append(this.f57194d);
        stringBuffer.append("\r\nEnterTimeStampMs:0\r\nRedDotCtrlType:0\r\nRedDotShowInfoType:0\r\nRedDotTipsID:");
        stringBuffer.append(this.f57195e);
        return stringBuffer.toString();
    }
}
