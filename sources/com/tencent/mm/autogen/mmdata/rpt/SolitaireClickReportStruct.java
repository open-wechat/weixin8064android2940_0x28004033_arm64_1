package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SolitaireClickReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57909d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57910e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f57911f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57912g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f57913h = "";

    @Override // ql3.a
    public int g() {
        return 18258;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57909d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57910e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57911f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57912g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57913h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57909d);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57910e);
        stringBuffer.append("\r\nClickType:");
        stringBuffer.append(this.f57911f);
        stringBuffer.append("\r\nSourceType:");
        stringBuffer.append(this.f57912g);
        stringBuffer.append("\r\nIdentifier:");
        stringBuffer.append(this.f57913h);
        return stringBuffer.toString();
    }
}
