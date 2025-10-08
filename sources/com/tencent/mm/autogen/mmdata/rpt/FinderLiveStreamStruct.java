package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLiveStreamStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f54547f;

    /* renamed from: h, reason: collision with root package name */
    public long f54549h;

    /* renamed from: i, reason: collision with root package name */
    public long f54550i;

    /* renamed from: k, reason: collision with root package name */
    public long f54552k;

    /* renamed from: n, reason: collision with root package name */
    public int f54555n;

    /* renamed from: d, reason: collision with root package name */
    public String f54545d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54546e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f54548g = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54551j = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f54553l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54554m = "";

    @Override // ql3.a
    public int g() {
        return 21017;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54545d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54546e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54547f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54548g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54549h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54550i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54551j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54552k);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f54553l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54554m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54555n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FinderUsrname:");
        stringBuffer.append(this.f54545d);
        stringBuffer.append("\r\nFinderWxAppInfo:");
        stringBuffer.append(this.f54546e);
        stringBuffer.append("\r\nIsPrivate:");
        stringBuffer.append(this.f54547f);
        stringBuffer.append("\r\nFinderSessionId:");
        stringBuffer.append(this.f54548g);
        stringBuffer.append("\r\nActionTimeMs:");
        stringBuffer.append(this.f54549h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f54550i);
        stringBuffer.append("\r\nActionJson:");
        stringBuffer.append(this.f54551j);
        stringBuffer.append("\r\nSourceScene:");
        stringBuffer.append(this.f54552k);
        stringBuffer.append("\r\nConnectCount:0\r\nConnectDuration:");
        stringBuffer.append(this.f54553l);
        stringBuffer.append("\r\nParams:");
        stringBuffer.append(this.f54554m);
        stringBuffer.append("\r\nScreenType:");
        stringBuffer.append(this.f54555n);
        return stringBuffer.toString();
    }

    public FinderLiveStreamStruct p(String str) {
        this.f54551j = b("ActionJson", str, true);
        return this;
    }
}
