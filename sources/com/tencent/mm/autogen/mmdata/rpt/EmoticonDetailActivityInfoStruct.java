package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class EmoticonDetailActivityInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f53285d = "";

    @Override // ql3.a
    public int g() {
        return 23532;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53285d);
        stringBuffer.append(",0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("pid:");
        stringBuffer.append(this.f53285d);
        stringBuffer.append("\r\nscene:0\r\nchannelLinkExposure:0\r\nchannelLinkClick:0");
        return stringBuffer.toString();
    }
}
