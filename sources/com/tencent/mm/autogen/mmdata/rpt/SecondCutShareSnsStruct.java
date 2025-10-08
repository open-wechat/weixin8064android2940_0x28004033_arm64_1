package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SecondCutShareSnsStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57249d;

    /* renamed from: f, reason: collision with root package name */
    public long f57251f;

    /* renamed from: h, reason: collision with root package name */
    public long f57253h;

    /* renamed from: e, reason: collision with root package name */
    public String f57250e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57252g = "";

    /* renamed from: i, reason: collision with root package name */
    public long f57254i = -1;

    /* renamed from: j, reason: collision with root package name */
    public long f57255j = -1;

    @Override // ql3.a
    public int g() {
        return 21746;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57249d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57250e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57251f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57252g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57253h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57254i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57255j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f57249d);
        stringBuffer.append("\r\nPublishid:");
        stringBuffer.append(this.f57250e);
        stringBuffer.append("\r\nOutcome:");
        stringBuffer.append(this.f57251f);
        stringBuffer.append("\r\nMonmentSessionId:");
        stringBuffer.append(this.f57252g);
        stringBuffer.append("\r\ntemplateType:");
        stringBuffer.append(this.f57253h);
        stringBuffer.append("\r\nIsThumbExit:");
        stringBuffer.append(this.f57254i);
        stringBuffer.append("\r\nIsThumbBlack:");
        stringBuffer.append(this.f57255j);
        return stringBuffer.toString();
    }

    public SecondCutShareSnsStruct p(String str) {
        this.f57250e = b("Publishid", str, true);
        return this;
    }
}
