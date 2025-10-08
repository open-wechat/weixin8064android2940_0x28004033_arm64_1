package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderUITimeStruct extends a {

    /* renamed from: o, reason: collision with root package name */
    public long f55113o;

    /* renamed from: d, reason: collision with root package name */
    public String f55102d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55103e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f55104f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55105g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55106h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f55107i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f55108j = "";

    /* renamed from: k, reason: collision with root package name */
    public long f55109k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f55110l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f55111m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f55112n = "";

    /* renamed from: p, reason: collision with root package name */
    public long f55114p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f55115q = 0;

    /* renamed from: r, reason: collision with root package name */
    public String f55116r = "";

    @Override // ql3.a
    public int g() {
        return 19943;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55102d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55103e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55104f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55105g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55106h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55107i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55108j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55109k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55110l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55111m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55112n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55113o);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55114p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55115q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55116r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f55102d);
        stringBuffer.append("\r\nPageName:");
        stringBuffer.append(this.f55103e);
        stringBuffer.append("\r\nStayTimeMs:");
        stringBuffer.append(this.f55104f);
        stringBuffer.append("\r\nEnterTimeMs:");
        stringBuffer.append(this.f55105g);
        stringBuffer.append("\r\nExitTimeMs:");
        stringBuffer.append(this.f55106h);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f55107i);
        stringBuffer.append("\r\nSid:");
        stringBuffer.append(this.f55108j);
        stringBuffer.append("\r\nreportType:");
        stringBuffer.append(this.f55109k);
        stringBuffer.append("\r\nFinderContextID:");
        stringBuffer.append(this.f55110l);
        stringBuffer.append("\r\nExtraInfo:");
        stringBuffer.append(this.f55111m);
        stringBuffer.append("\r\nenterSourceInfo:");
        stringBuffer.append(this.f55112n);
        stringBuffer.append("\r\nModeFlag:");
        stringBuffer.append(this.f55113o);
        stringBuffer.append("\r\nisNewNearbyLife:0\r\nenterType:");
        stringBuffer.append(this.f55114p);
        stringBuffer.append("\r\nlastSessionEnterType:");
        stringBuffer.append(this.f55115q);
        stringBuffer.append("\r\nsdkEnterMethod:");
        stringBuffer.append(this.f55116r);
        return stringBuffer.toString();
    }
}
