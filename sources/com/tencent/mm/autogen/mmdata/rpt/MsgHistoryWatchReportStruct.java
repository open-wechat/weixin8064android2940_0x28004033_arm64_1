package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MsgHistoryWatchReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56369d;

    /* renamed from: e, reason: collision with root package name */
    public String f56370e = "";

    @Override // ql3.a
    public int g() {
        return 22335;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f56369d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56370e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:0\r\nChatType:");
        stringBuffer.append(this.f56369d);
        stringBuffer.append("\r\nChatNameStr:");
        stringBuffer.append(this.f56370e);
        return stringBuffer.toString();
    }
}
