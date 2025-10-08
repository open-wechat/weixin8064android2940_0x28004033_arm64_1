package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveMicConnectReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54346d;

    /* renamed from: e, reason: collision with root package name */
    public String f54347e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54348f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54349g = "";

    @Override // ql3.a
    public int g() {
        return 28323;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54346d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54347e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54348f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54349g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("opType:");
        stringBuffer.append(this.f54346d);
        stringBuffer.append("\r\nopMsg:");
        stringBuffer.append(this.f54347e);
        stringBuffer.append("\r\nuserId:");
        stringBuffer.append(this.f54348f);
        stringBuffer.append("\r\nliveId:");
        stringBuffer.append(this.f54349g);
        return stringBuffer.toString();
    }
}
