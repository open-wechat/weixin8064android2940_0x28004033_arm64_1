package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class X2CReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60156d = "";

    @Override // ql3.a
    public int g() {
        return 25412;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60156d);
        stringBuffer.append(",0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("LayoutName:");
        stringBuffer.append(this.f60156d);
        stringBuffer.append("\r\nCost:0\r\nInflateTimeStamp:0\r\nX2COpenFlag:0\r\nTimes:0\r\nInnerVersion:0");
        return stringBuffer.toString();
    }
}
