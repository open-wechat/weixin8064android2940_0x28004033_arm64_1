package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class RedDotTitleDropStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57005d;

    /* renamed from: i, reason: collision with root package name */
    public long f57010i;

    /* renamed from: j, reason: collision with root package name */
    public long f57011j;

    /* renamed from: e, reason: collision with root package name */
    public String f57006e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57007f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f57008g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f57009h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f57012k = "";

    @Override // ql3.a
    public int g() {
        return 23363;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57005d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57006e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57007f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57008g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57009h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57010i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57011j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57012k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("reddotCtrlType:");
        stringBuffer.append(this.f57005d);
        stringBuffer.append("\r\nredDotTipsId:");
        stringBuffer.append(this.f57006e);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f57007f);
        stringBuffer.append("\r\nreportText:");
        stringBuffer.append(this.f57008g);
        stringBuffer.append("\r\ntitle:");
        stringBuffer.append(this.f57009h);
        stringBuffer.append("\r\nactionType:");
        stringBuffer.append(this.f57010i);
        stringBuffer.append("\r\ndropReason:");
        stringBuffer.append(this.f57011j);
        stringBuffer.append("\r\nshowInfoPath:");
        stringBuffer.append(this.f57012k);
        return stringBuffer.toString();
    }
}
