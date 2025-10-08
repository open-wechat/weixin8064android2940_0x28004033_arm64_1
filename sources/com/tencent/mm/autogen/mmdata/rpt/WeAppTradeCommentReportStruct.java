package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppTradeCommentReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f59965d;

    /* renamed from: e, reason: collision with root package name */
    public int f59966e;

    /* renamed from: f, reason: collision with root package name */
    public int f59967f;

    /* renamed from: g, reason: collision with root package name */
    public String f59968g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59969h = "";

    @Override // ql3.a
    public int g() {
        return 27948;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59965d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59966e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59967f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59968g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59969h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f59965d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f59966e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59967f);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59968g);
        stringBuffer.append("\r\nActionNote:");
        stringBuffer.append(this.f59969h);
        return stringBuffer.toString();
    }
}
