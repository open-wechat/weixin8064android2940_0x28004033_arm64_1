package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class DoubleClickWechatReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53137d;

    /* renamed from: e, reason: collision with root package name */
    public long f53138e;

    /* renamed from: f, reason: collision with root package name */
    public long f53139f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f53140g = "";

    @Override // ql3.a
    public int g() {
        return 20134;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53137d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53138e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53139f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53140g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickMethod:");
        stringBuffer.append(this.f53137d);
        stringBuffer.append("\r\nUnreadNum:");
        stringBuffer.append(this.f53138e);
        stringBuffer.append("\r\nJumpToChatType:");
        stringBuffer.append(this.f53139f);
        stringBuffer.append("\r\nUserName:");
        stringBuffer.append(this.f53140g);
        return stringBuffer.toString();
    }
}
