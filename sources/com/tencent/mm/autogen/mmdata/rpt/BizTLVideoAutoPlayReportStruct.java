package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class BizTLVideoAutoPlayReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52731d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f52732e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f52733f = "";

    @Override // ql3.a
    public int g() {
        return 21001;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f52731d);
        stringBuffer.append(",0,0,0,0,0,0,0,0,0,0,0,");
        stringBuffer.append(this.f52732e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52733f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizUin:0\r\nVid:");
        stringBuffer.append(this.f52731d);
        stringBuffer.append("\r\nMsgId:0\r\nIdx:0\r\nAbsolutePosition:0\r\nSessionId:0\r\nAutoPlayId:0\r\nEventType:0\r\nPlayDuration:0\r\nVideoDuration:0\r\nBufferDuration:0\r\nNetworkType:0\r\nPlayScene:0\r\nFinderId:");
        stringBuffer.append(this.f52732e);
        stringBuffer.append("\r\nFeedId:");
        stringBuffer.append(this.f52733f);
        return stringBuffer.toString();
    }
}
