package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes15.dex */
public final class SearchStaytimeReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f57240f;

    /* renamed from: h, reason: collision with root package name */
    public long f57242h;

    /* renamed from: i, reason: collision with root package name */
    public long f57243i;

    /* renamed from: j, reason: collision with root package name */
    public long f57244j;

    /* renamed from: l, reason: collision with root package name */
    public long f57246l;

    /* renamed from: d, reason: collision with root package name */
    public String f57238d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57239e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57241g = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57245k = "";

    /* renamed from: m, reason: collision with root package name */
    public String f57247m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f57248n = "";

    @Override // ql3.a
    public int g() {
        return 25114;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57238d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57239e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57240f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57241g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57242h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57243i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57244j);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57245k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57246l);
        stringBuffer.append(",");
        stringBuffer.append(this.f57247m);
        stringBuffer.append(",");
        stringBuffer.append(this.f57248n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Query:");
        stringBuffer.append(this.f57238d);
        stringBuffer.append("\r\nSearchId:");
        stringBuffer.append(this.f57239e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f57240f);
        stringBuffer.append("\r\nParentSearchId:");
        stringBuffer.append(this.f57241g);
        stringBuffer.append("\r\nReqBusinessType:");
        stringBuffer.append(this.f57242h);
        stringBuffer.append("\r\nEventId:");
        stringBuffer.append(this.f57243i);
        stringBuffer.append("\r\nEventTimeStamp:");
        stringBuffer.append(this.f57244j);
        stringBuffer.append("\r\nStayTime:0\r\nExtInfo:");
        stringBuffer.append(this.f57245k);
        stringBuffer.append("\r\nPageType:");
        stringBuffer.append(this.f57246l);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57247m);
        stringBuffer.append("\r\nRequestId:");
        stringBuffer.append(this.f57248n);
        return stringBuffer.toString();
    }
}
