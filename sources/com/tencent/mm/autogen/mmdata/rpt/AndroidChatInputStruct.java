package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class AndroidChatInputStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52386d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f52387e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f52388f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52389g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52390h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f52391i = 0;

    @Override // ql3.a
    public int g() {
        return 16113;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52386d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52387e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52388f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52389g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52390h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52391i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FirstInputTimeStampMs:");
        stringBuffer.append(this.f52386d);
        stringBuffer.append("\r\nLastInputTimeStampMs:");
        stringBuffer.append(this.f52387e);
        stringBuffer.append("\r\nSendStampMs:");
        stringBuffer.append(this.f52388f);
        stringBuffer.append("\r\nClickCount:");
        stringBuffer.append(this.f52389g);
        stringBuffer.append("\r\nTextLength:");
        stringBuffer.append(this.f52390h);
        stringBuffer.append("\r\nEmojiCount:");
        stringBuffer.append(this.f52391i);
        return stringBuffer.toString();
    }
}
