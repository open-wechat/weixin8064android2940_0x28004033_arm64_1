package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class FinderLiveErrorReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f54318e;

    /* renamed from: g, reason: collision with root package name */
    public long f54320g;

    /* renamed from: h, reason: collision with root package name */
    public int f54321h;

    /* renamed from: d, reason: collision with root package name */
    public String f54317d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54319f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f54322i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54323j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f54324k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54325l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54326m = "";

    @Override // ql3.a
    public int g() {
        return 25510;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54317d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54318e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54319f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54320g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54321h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54322i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54323j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54324k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54325l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54326m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("playerLeaksTrace:");
        stringBuffer.append(this.f54317d);
        stringBuffer.append("\r\nopType:");
        stringBuffer.append(this.f54318e);
        stringBuffer.append("\r\nopMsg:");
        stringBuffer.append(this.f54319f);
        stringBuffer.append("\r\ninnerVersion:");
        stringBuffer.append(this.f54320g);
        stringBuffer.append("\r\nplayScene:");
        stringBuffer.append(this.f54321h);
        stringBuffer.append("\r\ntraceId:");
        stringBuffer.append(this.f54322i);
        stringBuffer.append("\r\nfirstTraceActivity:");
        stringBuffer.append(this.f54323j);
        stringBuffer.append("\r\nscanSouce:");
        stringBuffer.append(this.f54324k);
        stringBuffer.append("\r\nviewLink:");
        stringBuffer.append(this.f54325l);
        stringBuffer.append("\r\nleakReason:");
        stringBuffer.append(this.f54326m);
        return stringBuffer.toString();
    }
}
