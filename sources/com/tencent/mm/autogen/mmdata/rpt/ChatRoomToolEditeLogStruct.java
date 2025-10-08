package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ChatRoomToolEditeLogStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52930e;

    /* renamed from: d, reason: collision with root package name */
    public String f52929d = "";

    /* renamed from: f, reason: collision with root package name */
    public long f52931f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52932g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52933h = 0;

    @Override // ql3.a
    public int g() {
        return 19437;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52929d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52930e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52931f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52932g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52933h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomusrname:");
        stringBuffer.append(this.f52929d);
        stringBuffer.append("\r\nexitType:");
        stringBuffer.append(this.f52930e);
        stringBuffer.append("\r\nrole:");
        stringBuffer.append(this.f52931f);
        stringBuffer.append("\r\ntopBefore:");
        stringBuffer.append(this.f52932g);
        stringBuffer.append("\r\ntopAfter:");
        stringBuffer.append(this.f52933h);
        return stringBuffer.toString();
    }
}
