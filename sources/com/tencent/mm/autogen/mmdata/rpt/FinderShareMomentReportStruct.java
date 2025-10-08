package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class FinderShareMomentReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54982d;

    /* renamed from: g, reason: collision with root package name */
    public long f54985g;

    /* renamed from: e, reason: collision with root package name */
    public String f54983e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54984f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54986h = "";

    @Override // ql3.a
    public int g() {
        return 21181;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54982d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54983e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54984f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54985g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54986h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ForwardType:");
        stringBuffer.append(this.f54982d);
        stringBuffer.append("\r\nFeedid:");
        stringBuffer.append(this.f54983e);
        stringBuffer.append("\r\nPublishid:");
        stringBuffer.append(this.f54984f);
        stringBuffer.append("\r\nOutcome:");
        stringBuffer.append(this.f54985g);
        stringBuffer.append("\r\nMonmentSessionId:");
        stringBuffer.append(this.f54986h);
        return stringBuffer.toString();
    }

    public FinderShareMomentReportStruct p(String str) {
        this.f54984f = b("Publishid", str, true);
        return this;
    }
}
