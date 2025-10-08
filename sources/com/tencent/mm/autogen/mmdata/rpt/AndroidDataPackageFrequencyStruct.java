package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class AndroidDataPackageFrequencyStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52392d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52393e = "";

    @Override // ql3.a
    public int g() {
        return 20808;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,0,0,0,");
        stringBuffer.append(this.f52392d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52393e);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:0\r\nReqNum:0\r\nRespNum:0\r\nDataStartTime:0\r\nDataEndTime:0\r\nReqContent:");
        stringBuffer.append(this.f52392d);
        stringBuffer.append("\r\nRespContent:");
        stringBuffer.append(this.f52393e);
        stringBuffer.append("\r\nDataNum:0");
        return stringBuffer.toString();
    }
}
