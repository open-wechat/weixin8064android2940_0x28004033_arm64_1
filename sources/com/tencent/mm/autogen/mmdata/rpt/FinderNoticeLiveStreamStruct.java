package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderNoticeLiveStreamStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f54612f;

    /* renamed from: h, reason: collision with root package name */
    public long f54614h;

    /* renamed from: i, reason: collision with root package name */
    public long f54615i;

    /* renamed from: k, reason: collision with root package name */
    public long f54617k;

    /* renamed from: m, reason: collision with root package name */
    public long f54619m;

    /* renamed from: d, reason: collision with root package name */
    public String f54610d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54611e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54613g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54616j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54618l = "";

    @Override // ql3.a
    public int g() {
        return 21106;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54610d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54611e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54612f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54613g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54614h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54615i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54616j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54617k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54618l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54619m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FinderUsrname:");
        stringBuffer.append(this.f54610d);
        stringBuffer.append("\r\nFinderWxAppInfo:");
        stringBuffer.append(this.f54611e);
        stringBuffer.append("\r\nIsPrivate:");
        stringBuffer.append(this.f54612f);
        stringBuffer.append("\r\nFinderSessionId:");
        stringBuffer.append(this.f54613g);
        stringBuffer.append("\r\nActionTimeMs:");
        stringBuffer.append(this.f54614h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f54615i);
        stringBuffer.append("\r\nActionJson:");
        stringBuffer.append(this.f54616j);
        stringBuffer.append("\r\nSourceScene:");
        stringBuffer.append(this.f54617k);
        stringBuffer.append("\r\nDescription:");
        stringBuffer.append(this.f54618l);
        stringBuffer.append("\r\nAdvancetype:");
        stringBuffer.append(this.f54619m);
        return stringBuffer.toString();
    }
}
