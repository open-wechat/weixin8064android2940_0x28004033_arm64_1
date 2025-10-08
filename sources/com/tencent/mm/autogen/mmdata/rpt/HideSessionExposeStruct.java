package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class HideSessionExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55618d = "";

    @Override // ql3.a
    public int g() {
        return 21170;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55618d);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ShowUpScene:0\r\nChatName:");
        stringBuffer.append(this.f55618d);
        stringBuffer.append("\r\nSessionType:0");
        return stringBuffer.toString();
    }
}
