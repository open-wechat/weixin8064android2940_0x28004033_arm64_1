package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAKoubeiEventReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59026d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59027e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59028f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f59029g;

    /* renamed from: h, reason: collision with root package name */
    public long f59030h;

    @Override // ql3.a
    public int g() {
        return 31125;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59026d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59027e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59028f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59029g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59030h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f59026d);
        stringBuffer.append("\r\npagePath:");
        stringBuffer.append(this.f59027e);
        stringBuffer.append("\r\nsessionBuffer:");
        stringBuffer.append(this.f59028f);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f59029g);
        stringBuffer.append("\r\nsource:");
        stringBuffer.append(this.f59030h);
        return stringBuffer.toString();
    }
}
