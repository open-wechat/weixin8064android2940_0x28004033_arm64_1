package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveErrorCodeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55755d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55756e = "";

    @Override // ql3.a
    public int g() {
        return 19968;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55755d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55756e);
        stringBuffer.append(",0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomId:");
        stringBuffer.append(this.f55755d);
        stringBuffer.append("\r\nliveId:0\r\nmicId:");
        stringBuffer.append(this.f55756e);
        stringBuffer.append("\r\nliveRole:0\r\ngroupRole:0\r\nlinkStatus:0\r\naudienceMode:0\r\nerrorCode:0");
        return stringBuffer.toString();
    }
}
