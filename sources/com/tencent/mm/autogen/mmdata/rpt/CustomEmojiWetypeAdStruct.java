package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class CustomEmojiWetypeAdStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53031d;

    /* renamed from: e, reason: collision with root package name */
    public String f53032e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f53033f;

    /* renamed from: g, reason: collision with root package name */
    public long f53034g;

    @Override // ql3.a
    public int g() {
        return 28807;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53031d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53032e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53033f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53034g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f53031d);
        stringBuffer.append("\r\ntips:");
        stringBuffer.append(this.f53032e);
        stringBuffer.append("\r\nhasreddot:");
        stringBuffer.append(this.f53033f);
        stringBuffer.append("\r\nreddottype:");
        stringBuffer.append(this.f53034g);
        return stringBuffer.toString();
    }
}
