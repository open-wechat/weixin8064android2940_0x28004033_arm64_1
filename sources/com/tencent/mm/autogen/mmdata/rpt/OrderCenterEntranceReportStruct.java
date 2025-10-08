package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class OrderCenterEntranceReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56902d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56903e = "";

    @Override // ql3.a
    public int g() {
        return 31116;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56902d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56903e);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EventName:");
        stringBuffer.append(this.f56902d);
        stringBuffer.append("\r\nEventObject:");
        stringBuffer.append(this.f56903e);
        stringBuffer.append("\r\nEnterFrom:0\r\nRedDotState:0");
        return stringBuffer.toString();
    }
}
