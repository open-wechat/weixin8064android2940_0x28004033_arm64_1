package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class AiWeixinConversionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f52371d = "";

    @Override // ql3.a
    public int g() {
        return 0;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f52371d);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("index:0\r\nusrType:");
        stringBuffer.append(this.f52371d);
        stringBuffer.append("\r\nisTop:0\r\nlastTime:0\r\nsil:0\r\nunread:0");
        return stringBuffer.toString();
    }
}
