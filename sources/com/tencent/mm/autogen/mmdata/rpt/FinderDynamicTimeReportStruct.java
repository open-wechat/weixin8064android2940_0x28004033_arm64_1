package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FinderDynamicTimeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53858d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f53859e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f53860f = "";

    @Override // ql3.a
    public int g() {
        return 23584;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f53858d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53859e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f53860f);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OldTime:0\r\nNewTime:0\r\nConfigJson:");
        stringBuffer.append(this.f53858d);
        stringBuffer.append("\r\nStayTimeMs:0\r\nSessionId:");
        stringBuffer.append(this.f53859e);
        stringBuffer.append("\r\nExitTimeMs:0\r\nTipsId:");
        stringBuffer.append(this.f53860f);
        stringBuffer.append("\r\nCtrlType:0\r\nDropRedDotCount:0\r\nDeepReadCount:0\r\nIsReset:0");
        return stringBuffer.toString();
    }
}
