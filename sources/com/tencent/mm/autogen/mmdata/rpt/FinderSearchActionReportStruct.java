package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderSearchActionReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f54933f;

    /* renamed from: j, reason: collision with root package name */
    public long f54937j;

    /* renamed from: k, reason: collision with root package name */
    public long f54938k;

    /* renamed from: l, reason: collision with root package name */
    public long f54939l;

    /* renamed from: m, reason: collision with root package name */
    public long f54940m;

    /* renamed from: n, reason: collision with root package name */
    public long f54941n;

    /* renamed from: o, reason: collision with root package name */
    public long f54942o;

    /* renamed from: d, reason: collision with root package name */
    public String f54931d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54932e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54934g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f54935h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54936i = "";

    @Override // ql3.a
    public int g() {
        return 21690;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54931d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54932e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54933f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54934g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54935h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54936i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54937j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54938k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54939l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54940m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54941n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54942o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionId:");
        stringBuffer.append(this.f54931d);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f54932e);
        stringBuffer.append("\r\nmyAccountType:");
        stringBuffer.append(this.f54933f);
        stringBuffer.append("\r\nsearchSessionId:");
        stringBuffer.append(this.f54934g);
        stringBuffer.append("\r\nrequestId:");
        stringBuffer.append(this.f54935h);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f54936i);
        stringBuffer.append("\r\nsearchScene:");
        stringBuffer.append(this.f54937j);
        stringBuffer.append("\r\nsearchType:");
        stringBuffer.append(this.f54938k);
        stringBuffer.append("\r\ncommentScene:");
        stringBuffer.append(this.f54939l);
        stringBuffer.append("\r\nsearchResultType:");
        stringBuffer.append(this.f54940m);
        stringBuffer.append("\r\nisAccountEmpty:");
        stringBuffer.append(this.f54941n);
        stringBuffer.append("\r\nisFeedEmpty:");
        stringBuffer.append(this.f54942o);
        return stringBuffer.toString();
    }
}
