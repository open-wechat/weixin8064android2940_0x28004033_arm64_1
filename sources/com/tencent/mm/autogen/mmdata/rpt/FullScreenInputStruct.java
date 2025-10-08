package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FullScreenInputStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55427d;

    /* renamed from: e, reason: collision with root package name */
    public long f55428e;

    /* renamed from: f, reason: collision with root package name */
    public String f55429f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55430g = "";

    @Override // ql3.a
    public int g() {
        return 26699;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55427d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55428e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55429f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55430g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f55427d);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f55428e);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f55429f);
        stringBuffer.append("\r\nWording:");
        stringBuffer.append(this.f55430g);
        return stringBuffer.toString();
    }
}
