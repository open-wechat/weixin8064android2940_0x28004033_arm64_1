package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class SessionFlowReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57356d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57357e = "";

    @Override // ql3.a
    public int g() {
        return 16678;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f57356d);
        stringBuffer.append(",0,0,0,0,0,");
        stringBuffer.append(this.f57357e);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PID:0\r\nPName:");
        stringBuffer.append(this.f57356d);
        stringBuffer.append("\r\nSeq:0\r\nTbe:0\r\nSessionCount:0\r\nSubSeq:0\r\nSubSeqSum:0\r\nFlow:");
        stringBuffer.append(this.f57357e);
        stringBuffer.append("\r\nIn:0");
        return stringBuffer.toString();
    }
}
