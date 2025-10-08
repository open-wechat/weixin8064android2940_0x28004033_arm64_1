package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class PatTailUpdateExpLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56929d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56930e = "";

    @Override // ql3.a
    public int g() {
        return 21884;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,0,");
        stringBuffer.append(this.f56929d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56930e);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:0\r\nscene:0\r\nPatTime:0\r\nUsername:");
        stringBuffer.append(this.f56929d);
        stringBuffer.append("\r\nChatroomName:");
        stringBuffer.append(this.f56930e);
        stringBuffer.append("\r\nErrorCode:0\r\nactionTS:0");
        return stringBuffer.toString();
    }
}
