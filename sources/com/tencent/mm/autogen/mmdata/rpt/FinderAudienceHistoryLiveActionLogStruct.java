package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderAudienceHistoryLiveActionLogStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53667e;

    /* renamed from: i, reason: collision with root package name */
    public long f53671i;

    /* renamed from: d, reason: collision with root package name */
    public String f53666d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53668f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53669g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53670h = "";

    @Override // ql3.a
    public int g() {
        return 23432;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f53666d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53667e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53668f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53669g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53670h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53671i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("actionts:0\r\ncontextid:");
        stringBuffer.append(this.f53666d);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f53667e);
        stringBuffer.append("\r\nliveid:");
        stringBuffer.append(this.f53668f);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f53669g);
        stringBuffer.append("\r\nindex:");
        stringBuffer.append(this.f53670h);
        stringBuffer.append("\r\nactionts_new:");
        stringBuffer.append(this.f53671i);
        return stringBuffer.toString();
    }
}
