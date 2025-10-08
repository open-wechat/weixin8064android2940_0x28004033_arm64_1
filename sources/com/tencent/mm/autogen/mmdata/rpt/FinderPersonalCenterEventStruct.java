package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class FinderPersonalCenterEventStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f54640e;

    /* renamed from: f, reason: collision with root package name */
    public long f54641f;

    /* renamed from: g, reason: collision with root package name */
    public long f54642g;

    /* renamed from: h, reason: collision with root package name */
    public long f54643h;

    /* renamed from: i, reason: collision with root package name */
    public long f54644i;

    /* renamed from: j, reason: collision with root package name */
    public long f54645j;

    /* renamed from: k, reason: collision with root package name */
    public long f54646k;

    /* renamed from: d, reason: collision with root package name */
    public String f54639d = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54647l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54648m = "";

    @Override // ql3.a
    public int g() {
        return 20372;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54639d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54640e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54641f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54642g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54643h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54644i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54645j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54646k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54647l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54648m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f54639d);
        stringBuffer.append("\r\nEnterTimeMs:");
        stringBuffer.append(this.f54640e);
        stringBuffer.append("\r\nIsRedDotEnter:");
        stringBuffer.append(this.f54641f);
        stringBuffer.append("\r\nEvent:");
        stringBuffer.append(this.f54642g);
        stringBuffer.append("\r\nBannerType:");
        stringBuffer.append(this.f54643h);
        stringBuffer.append("\r\nEventTime:");
        stringBuffer.append(this.f54644i);
        stringBuffer.append("\r\nIsHaveRedDot:");
        stringBuffer.append(this.f54645j);
        stringBuffer.append("\r\nMsgCnt:");
        stringBuffer.append(this.f54646k);
        stringBuffer.append("\r\nRedDotCountDetail:");
        stringBuffer.append(this.f54647l);
        stringBuffer.append("\r\nfinderusername:");
        stringBuffer.append(this.f54648m);
        return stringBuffer.toString();
    }
}
