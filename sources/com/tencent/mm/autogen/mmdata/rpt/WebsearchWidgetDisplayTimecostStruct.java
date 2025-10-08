package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WebsearchWidgetDisplayTimecostStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60041d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f60042e = "";

    @Override // ql3.a
    public int g() {
        return 15831;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60041d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60042e);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f60041d);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f60042e);
        stringBuffer.append("\r\ntimecost:0\r\nhasInitData:0");
        return stringBuffer.toString();
    }
}
