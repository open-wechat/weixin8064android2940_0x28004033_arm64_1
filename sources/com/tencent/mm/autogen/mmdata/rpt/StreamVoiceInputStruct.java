package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class StreamVoiceInputStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58067d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f58068e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58069f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f58070g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58071h = "";

    @Override // ql3.a
    public int g() {
        return 15493;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58067d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58068e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58069f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58070g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58071h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("LogType:");
        stringBuffer.append(this.f58067d);
        stringBuffer.append("\r\nWechatLanguage:");
        stringBuffer.append(this.f58068e);
        stringBuffer.append("\r\nInputLanguage:");
        stringBuffer.append(this.f58069f);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f58070g);
        stringBuffer.append("\r\nWording:");
        stringBuffer.append(this.f58071h);
        return stringBuffer.toString();
    }
}
