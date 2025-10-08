package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WebSearchViewStayDurationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60039d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f60040e = "";

    @Override // ql3.a
    public int g() {
        return 21202;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,");
        stringBuffer.append(this.f60039d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60040e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SearchScene:0\r\nEnterScene:0\r\nContent:");
        stringBuffer.append(this.f60039d);
        stringBuffer.append("\r\nstaytime:0\r\nconnectid:");
        stringBuffer.append(this.f60040e);
        return stringBuffer.toString();
    }
}
