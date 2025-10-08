package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WeSportFinderStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60011d;

    /* renamed from: e, reason: collision with root package name */
    public long f60012e;

    /* renamed from: g, reason: collision with root package name */
    public long f60014g;

    /* renamed from: h, reason: collision with root package name */
    public long f60015h;

    /* renamed from: f, reason: collision with root package name */
    public String f60013f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f60016i = "";

    @Override // ql3.a
    public int g() {
        return 27236;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60011d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60012e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60013f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60014g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60015h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60016i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("pageName:");
        stringBuffer.append(this.f60011d);
        stringBuffer.append("\r\ninfoSource:");
        stringBuffer.append(this.f60012e);
        stringBuffer.append("\r\ninfoSourceName:");
        stringBuffer.append(this.f60013f);
        stringBuffer.append("\r\nifHasFinder:");
        stringBuffer.append(this.f60014g);
        stringBuffer.append("\r\nifFinderClick:");
        stringBuffer.append(this.f60015h);
        stringBuffer.append("\r\nviewedUser:");
        stringBuffer.append(this.f60016i);
        return stringBuffer.toString();
    }
}
