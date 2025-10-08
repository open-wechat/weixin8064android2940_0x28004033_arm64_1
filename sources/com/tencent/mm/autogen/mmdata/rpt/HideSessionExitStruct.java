package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class HideSessionExitStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55611d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f55612e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f55613f;

    /* renamed from: g, reason: collision with root package name */
    public long f55614g;

    /* renamed from: h, reason: collision with root package name */
    public long f55615h;

    /* renamed from: i, reason: collision with root package name */
    public long f55616i;

    /* renamed from: j, reason: collision with root package name */
    public long f55617j;

    @Override // ql3.a
    public int g() {
        return 21169;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55611d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55612e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55613f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55614g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55615h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55616i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55617j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterScene:");
        stringBuffer.append(this.f55611d);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f55612e);
        stringBuffer.append("\r\nEnterTimeStamp:");
        stringBuffer.append(this.f55613f);
        stringBuffer.append("\r\nExitTimeStamp:");
        stringBuffer.append(this.f55614g);
        stringBuffer.append("\r\nEnterChatType:");
        stringBuffer.append(this.f55615h);
        stringBuffer.append("\r\nExitChatType:");
        stringBuffer.append(this.f55616i);
        stringBuffer.append("\r\nExitHiddenStatus:");
        stringBuffer.append(this.f55617j);
        return stringBuffer.toString();
    }
}
