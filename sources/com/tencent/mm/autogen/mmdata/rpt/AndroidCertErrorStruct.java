package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class AndroidCertErrorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52381d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f52382e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f52383f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final String f52384g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52385h = "";

    @Override // ql3.a
    public int g() {
        return 15894;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52381d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52382e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52383f);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f52384g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52385h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f52381d);
        stringBuffer.append("\r\naction_result:");
        stringBuffer.append(this.f52382e);
        stringBuffer.append("\r\naction_code:");
        stringBuffer.append(this.f52383f);
        stringBuffer.append("\r\nsession:0\r\naction_ext:");
        stringBuffer.append(this.f52384g);
        stringBuffer.append("\r\nsession2:");
        stringBuffer.append(this.f52385h);
        return stringBuffer.toString();
    }
}
