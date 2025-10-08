package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class AppBrandCloseReasonStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52463e;

    /* renamed from: f, reason: collision with root package name */
    public long f52464f;

    /* renamed from: g, reason: collision with root package name */
    public long f52465g;

    /* renamed from: d, reason: collision with root package name */
    public String f52462d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52466h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52467i = "";

    @Override // ql3.a
    public int g() {
        return 21804;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52462d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52463e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52464f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52465g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52466h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52467i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appId:");
        stringBuffer.append(this.f52462d);
        stringBuffer.append("\r\nappType:");
        stringBuffer.append(this.f52463e);
        stringBuffer.append("\r\naliveTime:");
        stringBuffer.append(this.f52464f);
        stringBuffer.append("\r\nreason:");
        stringBuffer.append(this.f52465g);
        stringBuffer.append("\r\nflags:");
        stringBuffer.append(this.f52466h);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f52467i);
        return stringBuffer.toString();
    }
}
