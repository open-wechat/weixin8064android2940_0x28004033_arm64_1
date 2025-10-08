package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class TextStatusDoNotDisturbStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58275d;

    /* renamed from: e, reason: collision with root package name */
    public long f58276e;

    /* renamed from: f, reason: collision with root package name */
    public String f58277f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58278g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58279h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f58280i;

    @Override // ql3.a
    public int g() {
        return 28955;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58275d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58276e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58277f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58278g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58279h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58280i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f58275d);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f58276e);
        stringBuffer.append("\r\nChatname:");
        stringBuffer.append(this.f58277f);
        stringBuffer.append("\r\nToUsername:");
        stringBuffer.append(this.f58278g);
        stringBuffer.append("\r\nToTextstatusID:");
        stringBuffer.append(this.f58279h);
        stringBuffer.append("\r\nUserRole:");
        stringBuffer.append(this.f58280i);
        return stringBuffer.toString();
    }
}
