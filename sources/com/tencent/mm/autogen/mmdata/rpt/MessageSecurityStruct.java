package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MessageSecurityStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56302d;

    /* renamed from: g, reason: collision with root package name */
    public long f56305g;

    /* renamed from: i, reason: collision with root package name */
    public long f56307i;

    /* renamed from: e, reason: collision with root package name */
    public String f56303e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56304f = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56306h = "";

    @Override // ql3.a
    public int g() {
        return 23344;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56302d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56303e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56304f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56305g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56306h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56307i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("msgid:");
        stringBuffer.append(this.f56302d);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f56303e);
        stringBuffer.append("\r\nSendUser:");
        stringBuffer.append(this.f56304f);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f56305g);
        stringBuffer.append("\r\nBanDetail:");
        stringBuffer.append(this.f56306h);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f56307i);
        return stringBuffer.toString();
    }
}
