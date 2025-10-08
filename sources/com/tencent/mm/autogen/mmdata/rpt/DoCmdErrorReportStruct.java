package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class DoCmdErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53131d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53132e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f53133f;

    /* renamed from: g, reason: collision with root package name */
    public long f53134g;

    /* renamed from: h, reason: collision with root package name */
    public int f53135h;

    /* renamed from: i, reason: collision with root package name */
    public int f53136i;

    @Override // ql3.a
    public int g() {
        return 34876;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53131d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53132e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53133f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53134g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53135h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53136i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("wholeStack:");
        stringBuffer.append(this.f53131d);
        stringBuffer.append("\r\nreversion:");
        stringBuffer.append(this.f53132e);
        stringBuffer.append("\r\ncmdId:");
        stringBuffer.append(this.f53133f);
        stringBuffer.append("\r\ntime:");
        stringBuffer.append(this.f53134g);
        stringBuffer.append("\r\ncallSource:");
        stringBuffer.append(this.f53135h);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f53136i);
        return stringBuffer.toString();
    }
}
